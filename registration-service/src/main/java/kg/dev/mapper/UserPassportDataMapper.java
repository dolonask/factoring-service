package kg.dev.mapper;

import kg.dev.entities.UserPassportData;
import kg.dev.model.UserPassportDataDTO;

public class UserPassportDataMapper {
    private UserPassportDataMapper() {
    }

    public static UserPassportDataDTO toDTO(UserPassportData userPassportData) {
        if (userPassportData == null) {
            return null;
        }

        return UserPassportDataDTO.builder()
                .id(userPassportData.getId())
                .passportNumber(userPassportData.getPassportNumber())
                .isMarried(userPassportData.isMarried())
                .issuedDate(userPassportData.getIssuedDate())
                .expiredDate(userPassportData.getExpiredDate())
                .passportFrontFile(FileDataMapper.toDto(userPassportData.getPassportFrontFile()))
                .passportBackFile(FileDataMapper.toDto(userPassportData.getPassportBackFile()))
                .entrepreneurFile(FileDataMapper.toDto(userPassportData.getEntrepreneurFile()))
                .passportFrontPartnerFile(FileDataMapper.toDto(userPassportData.getPassportFrontPartnerFile()))
                .passportBackPartnerFile(FileDataMapper.toDto(userPassportData.getPassportBackPartnerFile()))
                .marriageCertificateFile(FileDataMapper.toDto(userPassportData.getMarriageCertificateFile()))
                .createdAt(userPassportData.getCreatedAt())
                .deletedAt(userPassportData.getDeletedAt())
                .build();
    }

    public static UserPassportData toEntity(UserPassportDataDTO dto) {
        if (dto == null) {
            return null;
        }

        UserPassportData userPassportData = new UserPassportData();
        userPassportData.setId(dto.getId());
        userPassportData.setPassportNumber(dto.getPassportNumber());
        userPassportData.setMarried(dto.isMarried());
        userPassportData.setIssuedDate(dto.getIssuedDate());
        userPassportData.setExpiredDate(dto.getExpiredDate());
        userPassportData.setPassportFrontFile(FileDataMapper.toEntity(dto.getPassportFrontFile()));
        userPassportData.setPassportBackFile(FileDataMapper.toEntity(dto.getPassportBackFile()));
        userPassportData.setEntrepreneurFile(FileDataMapper.toEntity(dto.getEntrepreneurFile()));
        userPassportData.setPassportFrontPartnerFile(FileDataMapper.toEntity(dto.getPassportFrontPartnerFile()));
        userPassportData.setPassportBackPartnerFile(FileDataMapper.toEntity(dto.getPassportBackPartnerFile()));
        userPassportData.setMarriageCertificateFile(FileDataMapper.toEntity(dto.getMarriageCertificateFile()));
        userPassportData.setCreatedAt(dto.getCreatedAt());
        userPassportData.setDeletedAt(dto.getDeletedAt());
        userPassportData.setUserId(dto.getUserId());

        return userPassportData;
    }
}
