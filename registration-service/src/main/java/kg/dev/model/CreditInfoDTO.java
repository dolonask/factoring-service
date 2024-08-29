package kg.dev.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreditInfoDTO {
    private Double amount;
    private Integer maxPeriod;
    private Integer minPeriod;
    private Double percentage;
}
