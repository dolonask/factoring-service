package kg.dev.model;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * Поставщик
 * */

@Data
public class SupplierDto {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private AddressDTO address;
    private String bankRequisite;
    private BankInfoDTO bankInfo;
    private LocalDateTime dateOfRegistration;
    private FileDTO agreementFile;
    private LocalDateTime agreementStartDate;
    private LocalDateTime agreementEndDate;
}
