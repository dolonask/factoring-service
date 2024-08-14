package kg.dev.model;


import lombok.Data;

@Data
public class ClientApplicationConfirmDTO {
    private Long factoringApplicationId;
    private CreditDTO credit;
    private MkkDTO mkk;
    private String code;
    private SalesPointDTO salesPoint;
}
