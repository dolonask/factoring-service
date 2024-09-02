package kg.dev.manager;

import kg.dev.commonmodel.PageResponse;
import kg.dev.entities.*;
import kg.dev.entities.enums.FactoringApplicationStatus;
import kg.dev.entities.enums.UserMkkDataStatus;
import kg.dev.exception.AuthException;
import kg.dev.exception.OtpException;
import kg.dev.exception.UnexpectedActionException;
import kg.dev.exception.ValidationException;
import kg.dev.mapper.FactoringApplicationMapper;
import kg.dev.model.*;
import kg.dev.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class FactoringApplicationManager {

    private final FactoringApplicationService factoringApplicationService;
    private final GoodsService goodsService;
    private final OneTimePasswordService oneTimePasswordService;
    private final MkkService mkkService;
    private final UserMkkDataService userMkkDataService;
    private final FactoringApplicationHistoryService factoringApplicationHistoryService;
    private final SupplierEmployeeService supplierEmployeeService;

    public static final List<FactoringApplicationStatus> ALL_STATUSES = List.of(
            FactoringApplicationStatus.CREATED,
            FactoringApplicationStatus.NEEDS_CONFIGURATION,
            FactoringApplicationStatus.WAITING_FOR_CONFIRMATION_CLIENT,
            FactoringApplicationStatus.WAITING_FOR_CONFIRMATION_MKK,
            FactoringApplicationStatus.APPROVED,
            FactoringApplicationStatus.DUPLICATED,
            FactoringApplicationStatus.CANCELLED,
            FactoringApplicationStatus.REJECTED,
            FactoringApplicationStatus.ON_HOLD,
            FactoringApplicationStatus.COMPLETED,
            FactoringApplicationStatus.IN_PROGRESS,
            FactoringApplicationStatus.PROCESSING
    );

    public ResponseEntity<FactoringApplicationDTO> createApplication(FactoringApplicationDTO factoringApplicationDTO) {
        Long currentUserId = getCurrentUserId();

        SupplierEmployee supplierEmployee = supplierEmployeeService.fetchCurrentEmployeeCompany(currentUserId);

        FactoringApplication entity = FactoringApplicationMapper.toEntity(factoringApplicationDTO);
        entity.setActualStatus(FactoringApplicationStatus.CREATED);
        entity.setSupplier(new Supplier(supplierEmployee.getSupplierId()));
        factoringApplicationService.save(entity);
        double sum = 0.0;
        if (entity.getGoods() != null){
            for (FactoringApplicationGood good : entity.getGoods()) {
                good.setFactoringApplicationId(entity.getId());
                sum += good.getAmount();
            }
            goodsService.saveAll(entity.getGoods());
        }
        entity.setAmount(sum);
        entity.setFactoringNumber(String.valueOf(entity.getId()));
        factoringApplicationService.save(entity);

        FactoringApplicationDTO dto = FactoringApplicationMapper.toDTO(entity, entity.getGoods(), RequestType.SUPPLIER);
        return ResponseEntity.ok(dto);
    }

    public ResponseEntity<FactoringApplicationDTO> confirmApplication(ClientApplicationConfirmDTO confirmDTO) {

        Long currentUserId = getCurrentUserId();

        FactoringApplication factoringApplicationEntity = factoringApplicationService.fetchById(confirmDTO.getFactoringApplicationId());

        validateOwner(factoringApplicationEntity.getSalesPoint(), currentUserId);

        if (!FactoringApplicationStatus.WAITING_FOR_CONFIRMATION_CLIENT.equals(factoringApplicationEntity.getActualStatus())){
            throw new UnexpectedActionException(HttpStatus.UNPROCESSABLE_ENTITY.value(), "Статус заявки должен быть в ожидании подтверждения от владельца торговой точки");
        }

        Optional<OneTimePassword> oneTimePassword = oneTimePasswordService.fetchOtpByFactoringIdForConfirmation(factoringApplicationEntity.getId(), OneTimePassword.OtpStatus.ACTIVE);

        if (oneTimePassword.isEmpty()){
            throw new OtpException(HttpStatus.NOT_FOUND.value(), "Не найден код для подтверждения заросите еще раз");
        }

        OneTimePassword oneTimePasswordEntity = oneTimePassword.get();

        oneTimePasswordService.validateOtp(oneTimePasswordEntity, confirmDTO.getCode());

        oneTimePasswordService.confirm(oneTimePasswordEntity);

        mapStatusAndCreateHistory(factoringApplicationEntity, FactoringApplicationStatus.WAITING_FOR_CONFIRMATION_MKK, getCurrentUserId());

        factoringApplicationService.save(factoringApplicationEntity);

        FactoringApplicationDTO dto = FactoringApplicationMapper.toDTO(factoringApplicationEntity, Collections.emptyList(), RequestType.CLIENT);

        return ResponseEntity.ok(dto);
    }

    private void mapStatusAndCreateHistory(FactoringApplication factoringApplicationEntity, FactoringApplicationStatus nextStatus, Long currentUserId) {
        FactoringApplicationStatus currentStatus = factoringApplicationEntity.getActualStatus();
        factoringApplicationEntity.setPreviousStatus(currentStatus);
        factoringApplicationEntity.setActualStatus(nextStatus);
        factoringApplicationHistoryService.create(currentStatus, nextStatus, factoringApplicationEntity.getId(), currentUserId);
    }

    public ResponseEntity<FactoringApplicationDTO> configureApplication(ClientApplicationConfirmDTO confirmDTO) {
        Long currentUserId = getCurrentUserId();

        Long factoringApplicationId = confirmDTO.getFactoringApplicationId();

        FactoringApplication factoringApplicationEntity = factoringApplicationService.fetchById(factoringApplicationId);

        validateOwner(factoringApplicationEntity.getSalesPoint(), currentUserId);

        validate(confirmDTO);

        Mkk mkk = mkkService.fetchById(confirmDTO.getMkk().getId());

        User owner = factoringApplicationEntity.getSalesPoint().getOwner();

        UserMkkData userMkkData = userMkkDataService.findByUserIdAndMkkId(owner.getId(), mkk.getId(), UserMkkDataStatus.ACTIVE);

        validateLimit(userMkkData.getCreditAmountLimit(), confirmDTO.getCredit().getAmount());

        fillCreditInfo(factoringApplicationEntity, confirmDTO.getCredit());

        mapStatusAndCreateHistory(factoringApplicationEntity, FactoringApplicationStatus.WAITING_FOR_CONFIRMATION_CLIENT, currentUserId);

        factoringApplicationService.save(factoringApplicationEntity);

        oneTimePasswordService.generateConfirmOtp(factoringApplicationEntity, owner);

        List<FactoringApplicationGood> factoringApplicationGoods = goodsService.fetchAllByIds(List.of(factoringApplicationEntity.getId()));

        FactoringApplicationDTO dto = FactoringApplicationMapper.toDTO(factoringApplicationEntity, factoringApplicationGoods, RequestType.CLIENT);

        return ResponseEntity.ok(dto);
    }

    private void fillCreditInfo(FactoringApplication factoringApplicationEntity, CreditDTO credit) {
        factoringApplicationEntity.setCreditAmount(credit.getAmount());
        factoringApplicationEntity.setCreditPeriod(credit.getDays());
        factoringApplicationEntity.setStartDateCredit(credit.getStartDate());
        factoringApplicationEntity.setEndDateCredit(credit.getEndDate());
        factoringApplicationEntity.setOverpayAmount(credit.getOverPaymentAmount());
    }

    private void validateOwner(SalesPoint salesPoint, Long currentUserId) {
        if (salesPoint == null) {
            throw new ValidationException(HttpStatus.BAD_REQUEST.value(), "Отсутствует торговая точка");
        }

        if (salesPoint.getOwner() == null) {
            throw new ValidationException(HttpStatus.BAD_REQUEST.value(), "У торговой точки нет владельца");
        }

        if (currentUserId == null) {
            throw new ValidationException(HttpStatus.UNAUTHORIZED.value(), "Нет записи о владельце торговой точки");
        }

        if (!salesPoint.getOwner().getId().equals(currentUserId)) {
            throw new ValidationException(HttpStatus.BAD_REQUEST.value(), "Только владелец сможет настроить заявку для получения кредита");
        }
    }

    private void validateLimit(Double limit, Double amount) {
        if (amount > limit) {
            logAndThrow(HttpStatus.UNPROCESSABLE_ENTITY,
                    "Amount of credit:{} is more than limit:{}",
                    amount, limit,
                    "Сумма кредита превышает лимит");
        }
    }

    private void validate(ClientApplicationConfirmDTO confirmDTO) {
        validateMkk(confirmDTO);
        validateCredit(confirmDTO);
    }

    private void validateCredit(ClientApplicationConfirmDTO confirmDTO) {
        CreditDTO credit = confirmDTO.getCredit();

        if (credit == null || credit.getId() == null) {
            logAndThrow(HttpStatus.BAD_REQUEST,
                    "Credit is null:{}",
                    confirmDTO,
                    "Нет данных насчет кредита");
        }

        if (credit.getStartDate() == null) {
            logAndThrow(HttpStatus.BAD_REQUEST,
                    "Credit startDate is null:{}",
                    confirmDTO,
                    "Нет даты начала кредита");
        }

        if (credit.getDays() == null) {
            logAndThrow(HttpStatus.BAD_REQUEST,
                    "Credit days are null:{}",
                    confirmDTO,
                    "Отсутствует период кредита");
        }

        if (credit.getAmount() <= 0) {
            logAndThrow(HttpStatus.BAD_REQUEST,
                    "Credit amount is less than or equal 0:{}",
                    confirmDTO,
                    "Сумма кредита должна быть больше 0");
        }
    }

    private void validateMkk(ClientApplicationConfirmDTO confirmDTO) {
        if (confirmDTO.getMkk() == null || confirmDTO.getMkk().getId() == null) {
            logAndThrow(HttpStatus.BAD_REQUEST,
                    "Mkk id is missing:{}",
                    confirmDTO,
                    "Нет данных микрокредитной компании");
        }
    }

    private void logAndThrow(HttpStatus status, String logMessage, Object logArg, String exceptionMessage) {
        log.warn(logMessage, logArg);
        throw new ValidationException(status.value(), exceptionMessage);
    }

    private void logAndThrow(HttpStatus status, String logMessage, Object logArg1, Object logArg2, String exceptionMessage) {
        log.warn(logMessage, logArg1, logArg2);
        throw new ValidationException(status.value(), exceptionMessage);
    }

    public Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.getPrincipal() instanceof UserAuth) {
            UserAuth userAuth = (UserAuth) authentication.getPrincipal();
            return userAuth.getUserId();
        }

        throw new AuthException(HttpStatus.UNAUTHORIZED.value(), "Пользователь не авторизован");
    }

    @Transactional(readOnly = true)
    public PageResponse<FactoringApplicationDTO> getFactoringApplicationsByDateAndStatus(LocalDateTime startDate, LocalDateTime endDate, List<FactoringApplicationStatus> statuses, Pageable pageable, RequestType requestType) {
        Long currentUserId = getCurrentUserId();

        if (startDate == null) {
            startDate = LocalDateTime.now().with(LocalTime.MIN);
        }

        if (endDate == null) {
            endDate = LocalDateTime.now().plusDays(1).with(LocalTime.MIN);
        }

        if (statuses == null || statuses.isEmpty()) {
            statuses = ALL_STATUSES;
        }

        Page<FactoringApplication> page =
                factoringApplicationService.findAll(currentUserId, startDate, endDate, statuses, pageable);

        List<FactoringApplicationDTO> factoringApplicationDTOS = page.get().map(e -> {
            return FactoringApplicationMapper.toDTO(e, Collections.emptyList(), requestType);
        }).collect(Collectors.toList());

        Page<FactoringApplicationDTO> dtoPage = new PageImpl<>(factoringApplicationDTOS, pageable, page.getTotalElements());

        return PageResponse.<FactoringApplicationDTO>builder()
                .totalElements(dtoPage.getTotalElements())
                .totalPages(dtoPage.getTotalPages())
                .currentPage(dtoPage.getNumber())
                .size(dtoPage.getSize())
                .content(dtoPage.getContent())
                .build();
    }

    public ResponseEntity<FactoringApplicationDTO> cancel(Long factoringApplicationId) {
        Long currentUserId = getCurrentUserId();

        FactoringApplication factoringApplicationEntity = factoringApplicationService.fetchById(factoringApplicationId);

        validateOwner(factoringApplicationEntity.getSalesPoint(), currentUserId);

        if (FactoringApplicationStatus.CANCELLED.equals(factoringApplicationEntity.getActualStatus())){
            return ResponseEntity.ok(FactoringApplicationMapper.toDTO(factoringApplicationEntity, Collections.emptyList(), RequestType.CLIENT));
        }

        if (!FactoringApplicationStatus.WAITING_FOR_CONFIRMATION_CLIENT.equals(factoringApplicationEntity.getActualStatus()) || !FactoringApplicationStatus.CREATED.equals(factoringApplicationEntity.getActualStatus())) {
            throw new UnexpectedActionException(HttpStatus.UNPROCESSABLE_ENTITY.value(), "Статус заявки должен быть в ожидании подтверждения от владельца торговой точки");
        }

        factoringApplicationEntity.setActualStatus(FactoringApplicationStatus.CANCELLED);

        factoringApplicationService.save(factoringApplicationEntity);

        return ResponseEntity.ok(FactoringApplicationMapper.toDTO(factoringApplicationEntity, Collections.emptyList(), RequestType.CLIENT));
    }

    public ResponseEntity<FactoringApplicationDTO> fetchById(Long factoringApplicationId, RequestType requestType) {
        FactoringApplication factoringApplication = factoringApplicationService.fetchById(factoringApplicationId);
        List<FactoringApplicationGood> factoringApplicationGoods = goodsService.fetchAllByIds(List.of(factoringApplication.getId()));

        FactoringApplicationDTO dto = FactoringApplicationMapper.toDTO(factoringApplication, factoringApplicationGoods, requestType);

        return ResponseEntity.ok(dto);
    }

    @Transactional(readOnly = true)
    public PageResponse<FactoringApplicationDTO> getFactoringApplicationsByClientIdDateAndStatus(LocalDateTime startDate, LocalDateTime endDate, List<FactoringApplicationStatus> statuses, Pageable pageable, RequestType requestType) {
        Long currentUserId = getCurrentUserId();

        if (startDate == null) {
            startDate = LocalDateTime.now().with(LocalTime.MIN);
        }

        if (endDate == null) {
            endDate = LocalDateTime.now().plusDays(1).with(LocalTime.MIN);
        }

        if (statuses == null || statuses.isEmpty()) {
            statuses = ALL_STATUSES;
        }

        Page<FactoringApplication> page =
                factoringApplicationService.findAllByClientId(currentUserId, startDate, endDate, statuses, pageable);

        List<FactoringApplicationDTO> factoringApplicationDTOS = page.get().map(e -> {
            return FactoringApplicationMapper.toDTO(e, Collections.emptyList(), requestType);
        }).collect(Collectors.toList());

        Page<FactoringApplicationDTO> dtoPage = new PageImpl<>(factoringApplicationDTOS, pageable, page.getTotalElements());

        return PageResponse.<FactoringApplicationDTO>builder()
                .totalElements(dtoPage.getTotalElements())
                .totalPages(dtoPage.getTotalPages())
                .currentPage(dtoPage.getNumber())
                .size(dtoPage.getSize())
                .content(dtoPage.getContent())
                .build();
    }
}
