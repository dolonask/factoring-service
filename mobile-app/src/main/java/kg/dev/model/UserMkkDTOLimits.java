package kg.dev.model;

import lombok.Data;

@Data
public class UserMkkDTOLimits {
    private Long mkkId;
    private String name;
    private Double limit;
    private Double usedLimit;
}
