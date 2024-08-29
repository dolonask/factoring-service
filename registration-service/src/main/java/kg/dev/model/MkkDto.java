package kg.dev.model;

import lombok.Data;

import java.io.File;
import java.time.LocalDateTime;

@Data
public class MkkDto {
    private Long id;
    private String name;
    private LocalDateTime dateOfRegistration;
    private String certificateNumber;
    private String founder;
    private String phoneNumber;
    private FileDTO agreementFile;
    private AddressDTO address;
}
