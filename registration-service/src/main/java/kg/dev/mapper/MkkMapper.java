package kg.dev.mapper;

import kg.dev.entities.Mkk;
import kg.dev.entities.Region;
import kg.dev.model.AddressDTO;
import kg.dev.model.MkkDto;
import kg.dev.model.RegionDTO;

public class MkkMapper {
    public static Mkk toEntity(MkkDto mkkDto) {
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

    public static MkkDto toDTO(Mkk mkk) {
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
