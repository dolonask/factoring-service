package kg.dev.service;

import kg.dev.entities.Mkk;
import kg.dev.entities.Region;
import kg.dev.exceptions.EntityNotFoundException;
import kg.dev.mapper.FileDataMapper;
import kg.dev.model.AddressDTO;
import kg.dev.model.MkkDto;
import kg.dev.model.RegionDTO;
import kg.dev.repository.MkkRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class MkkService {

    private final MkkRepository mkkRepository;

    public MkkDto createMkk(MkkDto mkkDto) {
        Mkk mkk = convertToEntity(mkkDto);
        Mkk savedMkk = mkkRepository.save(mkk);
        return convertToDto(savedMkk);
    }

    public MkkDto updateMkk(Long id, MkkDto mkkDto) {
        Optional<Mkk> mkkOptional = mkkRepository.findById(id);
        if (mkkOptional.isPresent()) {
            Mkk mkk = mkkOptional.get();
            mkk.setName(mkkDto.getName());
            mkk.setDateOfRegistration(mkkDto.getDateOfRegistration());
            mkk.setCertificateNumber(mkkDto.getCertificateNumber());
            mkk.setFounderName(mkkDto.getFounder());
            mkk.setPhoneNumbers(mkkDto.getPhoneNumber());
            mkk.setAgreementFile(FileDataMapper.toEntity(mkkDto.getAgreementFile()));
            Mkk updatedMkk = mkkRepository.save(mkk);
            return convertToDto(updatedMkk);
        }
        return null;
    }

    public void deleteMkk(Long id) {
        mkkRepository.deleteById(id);
    }

    public MkkDto getMkkById(Long id) {
        Optional<Mkk> mkkOptional = mkkRepository.findById(id);
        return mkkOptional.map(this::convertToDto).orElse(null);
    }

    public Page<MkkDto> getAllMkks(int page, int size) {
        Page<Mkk> mkkPage = mkkRepository.findAll(PageRequest.of(page, size));
        return mkkPage.map(this::convertToDto);
    }

    public Mkk findById(Long mkkId) {
        return mkkRepository.findById(mkkId).orElseThrow(() -> new EntityNotFoundException(HttpStatus.NOT_FOUND.value(), "Нет данных о микрокредитной компании: " + mkkId));
    }

    private Mkk convertToEntity(MkkDto mkkDto) {
        Mkk mkk = new Mkk();
        mkk.setName(mkkDto.getName());
        mkk.setDateOfRegistration(mkkDto.getDateOfRegistration());
        mkk.setCertificateNumber(mkkDto.getCertificateNumber());
        mkk.setFounderName(mkkDto.getFounder());
        mkk.setPhoneNumbers(mkkDto.getPhoneNumber());
        if (mkkDto.getAgreementFile() != null) {
            mkk.setAgreementFile(FileDataMapper.toEntity(mkkDto.getAgreementFile()));
        }

        if (mkkDto.getAddress() != null) {
            mkk.setAddress(mkkDto.getAddress().getAddress());
            mkk.setLocation(mkkDto.getAddress().getLocation());
            if (mkkDto.getAddress().getRegion() != null && mkkDto.getAddress().getRegion().getId() != null) {
                mkk.setRegion(new Region(mkkDto.getAddress().getRegion().getId()));
            }
        }
        return mkk;
    }

    private MkkDto convertToDto(Mkk mkk) {
        MkkDto mkkDto = new MkkDto();
        mkkDto.setId(mkk.getId());
        mkkDto.setName(mkk.getName());
        mkkDto.setDateOfRegistration(mkk.getDateOfRegistration());
        mkkDto.setCertificateNumber(mkk.getCertificateNumber());
        mkkDto.setFounder(mkk.getFounderName());
        mkkDto.setPhoneNumber(mkk.getPhoneNumbers());
        AddressDTO addressDTO = new AddressDTO();
        addressDTO.setAddress(mkk.getAddress());
        addressDTO.setLocation(mkk.getLocation());
        if (addressDTO.getRegion() != null){
            addressDTO.setRegion(new RegionDTO(mkk.getRegion().getId(), mkk.getRegion().getName()));
        }
        mkkDto.setAddress(addressDTO);
        mkkDto.setAgreementFile(FileDataMapper.toDto(mkk.getAgreementFile()));
        return mkkDto;
    }
}
