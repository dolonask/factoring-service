package kg.dev.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ProfileDTO {
    private List<UserMkkDTOLimits> creditLimits;
}
