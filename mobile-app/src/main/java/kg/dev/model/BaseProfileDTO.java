package kg.dev.model;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
public class BaseProfileDTO {
    private String name;
    private String phone;
}
