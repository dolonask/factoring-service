package kg.dev.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MkkDto {
    private Long id;
    private String name;
    private String email;
    private String address;
    private LocalDateTime dateOfRegistration;
    private String certificateNumber;
    private String founder;
    private String phoneNumbers;
    private String agreementFileId;
}
