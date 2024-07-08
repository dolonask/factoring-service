package kg.dev.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SupplierDto {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String address;
    private LocalDateTime dateOfRegistration;
}
