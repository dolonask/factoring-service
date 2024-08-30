package kg.dev.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ProfileDTO {
    private String name;
    private String phone;
    private List<UserMkkDTOLimits> creditLimits;
}
