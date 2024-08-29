package kg.dev.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class UserPassportDataDTO {
    private Long id;

    private String passportNumber;
    private boolean isMarried;

    private LocalDateTime issuedDate;
    private LocalDateTime expiredDate;

    private FileDTO passportFrontFile;
    private FileDTO passportBackFile;
    private FileDTO entrepreneurFile;

    private FileDTO passportFrontPartnerFile;
    private FileDTO passportBackPartnerFile;
    private FileDTO marriageCertificateFile;

    private LocalDateTime createdAt;
    private LocalDateTime deletedAt;
    private Long userId;
}
