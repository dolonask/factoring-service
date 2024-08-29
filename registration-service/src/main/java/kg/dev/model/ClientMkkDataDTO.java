package kg.dev.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ClientMkkDataDTO {
    private MkkDto mkk;
    private ContractDTO contract;
    private CreditInfoDTO creditInfo;
}
