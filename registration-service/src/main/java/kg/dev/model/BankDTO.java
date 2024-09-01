package kg.dev.model;

import lombok.Data;

@Data
public class BankDTO {
    private Long id;
    private String name;

    public BankDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public BankDTO() {
    }
}
