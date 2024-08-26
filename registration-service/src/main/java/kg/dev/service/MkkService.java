package kg.dev.service;

import kg.dev.entities.Mkk;
import kg.dev.model.MkkDto;
import kg.dev.repository.MkkRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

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
            mkk.setEmail(mkkDto.getEmail());
            mkk.setAddress(mkkDto.getAddress());
            mkk.setDateOfRegistration(mkkDto.getDateOfRegistration());
            mkk.setCertificateNumber(mkkDto.getCertificateNumber());
            mkk.setFounder(mkkDto.getFounder());
            mkk.setPhoneNumbers(mkkDto.getPhoneNumbers());
            mkk.setAgreementFileId(mkkDto.getAgreementFileId());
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

    private Mkk convertToEntity(MkkDto mkkDto) {
        Mkk mkk = new Mkk();
        mkk.setName(mkkDto.getName());
        mkk.setEmail(mkkDto.getEmail());
        mkk.setAddress(mkkDto.getAddress());
        mkk.setDateOfRegistration(mkkDto.getDateOfRegistration());
        mkk.setCertificateNumber(mkkDto.getCertificateNumber());
        mkk.setFounder(mkkDto.getFounder());
        mkk.setPhoneNumbers(mkkDto.getPhoneNumbers());
        mkk.setAgreementFileId(mkkDto.getAgreementFileId());
        return mkk;
    }

    private MkkDto convertToDto(Mkk mkk) {
        MkkDto mkkDto = new MkkDto();
        mkkDto.setId(mkk.getId());
        mkkDto.setName(mkk.getName());
        mkkDto.setEmail(mkk.getEmail());
        mkkDto.setAddress(mkk.getAddress());
        mkkDto.setDateOfRegistration(mkk.getDateOfRegistration());
        mkkDto.setCertificateNumber(mkk.getCertificateNumber());
        mkkDto.setFounder(mkk.getFounder());
        mkkDto.setPhoneNumbers(mkk.getPhoneNumbers());
        mkkDto.setAgreementFileId(mkk.getAgreementFileId());
        return mkkDto;
    }
}
