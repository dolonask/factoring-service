package kg.dev.model;

import lombok.Data;

import java.util.List;

@Data
public class ClientSalesPointDTO {
    private Long clientId;
    private List<SalesPointDTO> salesPoints;
}
