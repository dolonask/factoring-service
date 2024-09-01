package kg.dev.service;

import kg.dev.commonmodel.PageResponse;
import kg.dev.entities.Mkk;
import kg.dev.entities.MkkEmployee;
import kg.dev.entities.User;
import kg.dev.entities.enums.RoleName;
import kg.dev.exceptions.EmployeeException;
import kg.dev.exceptions.EntityNotFoundException;
import kg.dev.mapper.MkkEmployeeMapper;
import kg.dev.commonmodel.EmployeeDTO;
import kg.dev.model.MkkEmployeeDTO;
import kg.dev.repository.MkkEmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MkkEmployeeService {


    private final MkkService mkkService;
    private final UserService userService;
    private final MkkEmployeeRepository mkkEmployeeRepository;

    public ResponseEntity<MkkEmployeeDTO> createEmployees(MkkEmployeeDTO employeeDTO) {
        Mkk mkk = mkkService.findById(employeeDTO.getOrganizationId());
        List<User> users = userService.fetchOrCreateBatch(employeeDTO.getEmployees(), RoleName.MKK_SPEC);

        List<MkkEmployee> existingEmployees = mkkEmployeeRepository.findAllByUserIdInAndDeletedAtIsNullAndIsActiveTrue(users.stream().map(User::getId).collect(Collectors.toList()));
        Set<Long> existingUserIds = existingEmployees.stream().map(MkkEmployee::getUserId).collect(Collectors.toSet());

        List<MkkEmployee> employeesToSave = new ArrayList<>();

        for (User user : users) {
            if (!existingUserIds.contains(user.getId())) {
                MkkEmployee mkkEmployee = new MkkEmployee();
                mkkEmployee.setMkkId(mkk.getId());
                mkkEmployee.setUserId(user.getId());
                mkkEmployee.setIsActive(true);
                employeesToSave.add(mkkEmployee);
            }
        }

        if (!employeesToSave.isEmpty()) {
            mkkEmployeeRepository.saveAll(employeesToSave);
            List<EmployeeDTO> createdEmployees = employeesToSave.stream().map(MkkEmployeeMapper::toDto).collect(Collectors.toList());
            employeeDTO.setEmployees(createdEmployees);
            return ResponseEntity.ok(employeeDTO);
        }
        return ResponseEntity.ok(employeeDTO);

    }

    public ResponseEntity<?> createEmployee(EmployeeDTO employeeDTO) {
        User user = userService.fetchOrCreate(employeeDTO.getUsername(), null, employeeDTO.getName(), employeeDTO.getEmail(), RoleName.MKK_SPEC, null);
        Optional<MkkEmployee> activeUserOptional = mkkEmployeeRepository.findByUserIdAndDeletedAtIsNullAndIsActive(user.getId(), true);
        if (activeUserOptional.isPresent()){
            MkkEmployee mkkEmployee = activeUserOptional.get();
            if (mkkEmployee.getMkkId().equals(employeeDTO.getOrganizationId())){
                throw new EmployeeException(HttpStatus.ALREADY_REPORTED.value(), "Данный специалист уже привязан к компании");
            }
            throw new EmployeeException(HttpStatus.UNPROCESSABLE_ENTITY.value(), "Данный сотрудник работает в другой компании");
        }
        MkkEmployee mkkEmployee = new MkkEmployee();
        mkkEmployee.setUserId(user.getId());
        mkkEmployee.setMkkId(employeeDTO.getOrganizationId());
        mkkEmployee.setName(employeeDTO.getName());
        mkkEmployee.setEmail(employeeDTO.getEmail());
        mkkEmployee.setUsername(employeeDTO.getUsername());

        mkkEmployeeRepository.save(mkkEmployee);

        return ResponseEntity.ok(MkkEmployeeMapper.toDto(mkkEmployee));
    }

    public ResponseEntity<PageResponse<EmployeeDTO>> searchEmployees(Long mkkId, String searchParam, Boolean isActive, int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<EmployeeDTO> employeePage = mkkEmployeeRepository.searchEmployees(mkkId, searchParam, isActive, pageable);

        return ResponseEntity.ok(PageResponse.<EmployeeDTO>builder()
                .totalElements(employeePage.getTotalElements())
                .totalPages(employeePage.getTotalPages())
                .currentPage(employeePage.getNumber())
                .size(employeePage.getSize())
                .content(employeePage.getContent())
                .build());
    }

    public ResponseEntity<EmployeeDTO> updateEmployee(EmployeeDTO employeeDTO) {
        Optional<User> optionalUser = userService.findById(employeeDTO.getUserId());

        if (!optionalUser.isPresent()) {
            throw new EntityNotFoundException(HttpStatus.CONTINUE.value(), "Пользователь не найден");
        }

        User user = optionalUser.get();

        if (!user.getUsername().equals(employeeDTO.getUsername())) {
            checkUniqueUser(employeeDTO.getUsername());
        }

        user.setUsername(employeeDTO.getUsername());
        user.setEmail(employeeDTO.getEmail());
        user.setName(employeeDTO.getName());

        userService.save(user);

        return ResponseEntity.ok(employeeDTO);
    }

    private void checkUniqueUser(String username) {
        Optional<User> existingOne = userService.findByUsername(username);
        if (existingOne.isPresent()){
            throw new EmployeeException(HttpStatus.CONFLICT.value(), "Пользователь с номером:" + username + "уже существует");
        }
    }

    public ResponseEntity<EmployeeDTO> deleteUser(Long employeeId) {
        Optional<MkkEmployee> optionalMkkEmployee = mkkEmployeeRepository.findById(employeeId);

        if (optionalMkkEmployee.isPresent()){
            MkkEmployee mkkEmployee = optionalMkkEmployee.get();
            mkkEmployee.setDeletedAt(LocalDateTime.now());
            mkkEmployee.setIsActive(false);
            mkkEmployeeRepository.save(mkkEmployee);
            return ResponseEntity.ok(MkkEmployeeMapper.toDto(mkkEmployee));
        }

        throw new EntityNotFoundException(HttpStatus.NOT_FOUND.value(), "Пользователь не найден");
    }
}
