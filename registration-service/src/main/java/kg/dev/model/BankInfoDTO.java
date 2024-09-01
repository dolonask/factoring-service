package kg.dev.model;

import lombok.Data;

@Data
public class BankInfoDTO {
    private Long bankId;
    private String bik;
    private String bankName;
    private String bankRequisite;
}
