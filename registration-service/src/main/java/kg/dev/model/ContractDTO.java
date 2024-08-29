package kg.dev.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ContractDTO {
    private String contractNumber;
    private String secretWord;
    private LocalDateTime contractStartTime;
    private LocalDateTime contractEndTime;
    private FileDTO contractFile;
}
