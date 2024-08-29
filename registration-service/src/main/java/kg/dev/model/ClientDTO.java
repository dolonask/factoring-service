package kg.dev.model;


import lombok.Data;

@Data
public class ClientDTO {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String pin;
    private UserPassportDataDTO userPassportData;
}
