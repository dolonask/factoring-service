package kg.dev.service;

import kg.dev.commonmodel.PageResponse;
import kg.dev.entities.Mkk;
import kg.dev.exceptions.EntityNotFoundException;
import kg.dev.mapper.FileDataMapper;
import kg.dev.mapper.MkkMapper;
import kg.dev.model.MkkDto;
import kg.dev.repository.MkkRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class MkkService {

    private final MkkRepository mkkRepository;

    public MkkDto createMkk(MkkDto mkkDto) {
        Mkk mkk = MkkMapper.toEntity(mkkDto);
        mkk.setDateOfRegistration(LocalDateTime.now());
        Mkk savedMkk = mkkRepository.save(mkk);
        return MkkMapper.toDTO(savedMkk);
    }

    public MkkDto updateMkk(Long id, MkkDto mkkDto) {
        Optional<Mkk> mkkOptional = mkkRepository.findById(id);
        if (mkkOptional.isPresent()) {
            Mkk mkk = mkkOptional.get();
            mkk.setName(mkkDto.getName());
            mkk.setCertificateNumber(mkkDto.getCertificateNumber());
            mkk.setFounderName(mkkDto.getFounder());
            mkk.setPhoneNumbers(mkkDto.getPhoneNumber());
            mkk.setAgreementFile(FileDataMapper.toEntity(mkkDto.getAgreementFile()));
            Mkk updatedMkk = mkkRepository.save(mkk);
            return MkkMapper.toDTO(updatedMkk);
        }
        return null;
    }

    public void deleteMkk(Long id) {
        Mkk mkk = mkkRepository.findById(id).orElseThrow(()-> new EntityNotFoundException(HttpStatus.NOT_FOUND.value(), "Нет такой организации"));
        if (mkk.getDeletedDate() != null){
            log.warn("MKK has been deactivated earlier");
            return;
        }
        mkk.setDeletedDate(LocalDateTime.now());
        mkkRepository.save(mkk);
    }

    public MkkDto getMkkById(Long id) {
        Optional<Mkk> mkkOptional = mkkRepository.findById(id);
        return mkkOptional.map(MkkMapper::toDTO).orElse(null);
    }

    public ResponseEntity<PageResponse<MkkDto>> getAllMkks(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Mkk> mkkPage = mkkRepository.findAll(pageable);
        Page<MkkDto> dtoPage = mkkPage.map(MkkMapper::toDTO);


        return ResponseEntity.ok(PageResponse.<MkkDto>builder()
                .totalElements(dtoPage.getTotalElements())
                .totalPages(dtoPage.getTotalPages())
                .currentPage(dtoPage.getNumber())
                .size(dtoPage.getSize())
                .content(dtoPage.getContent())
                .build());

    }

    public Mkk findById(Long mkkId) {
        return mkkRepository.findById(mkkId).orElseThrow(() -> new EntityNotFoundException(HttpStatus.NOT_FOUND.value(), "Нет данных о микрокредитной компании: " + mkkId));
    }


    public ResponseEntity<PageResponse<MkkDto>> searchMkks(String searchParam, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        if (!StringUtils.hasText(searchParam)) {
            searchParam = null;
        }
        Page<Mkk> mkkPage = mkkRepository.searchMkks(searchParam, pageable);

        Page<MkkDto> dtoPage = mkkPage.map(MkkMapper::toDTO);

        return ResponseEntity.ok(PageResponse.<MkkDto>builder()
                .totalElements(dtoPage.getTotalElements())
                .totalPages(dtoPage.getTotalPages())
                .currentPage(dtoPage.getNumber())
                .size(dtoPage.getSize())
                .content(dtoPage.getContent())
                .build());
    }
}
