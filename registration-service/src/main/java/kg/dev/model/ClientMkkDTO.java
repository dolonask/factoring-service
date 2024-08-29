package kg.dev.model;

import lombok.Data;

import java.util.List;

@Data
public class ClientMkkDTO {
    private Long clientId;
    private List<ClientMkkDataDTO> mkks;
}
