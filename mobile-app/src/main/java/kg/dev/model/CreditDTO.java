package kg.dev.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreditDTO {
    private Long id;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Integer days;
    private Double amount;
    private Double overPaymentAmount;
}