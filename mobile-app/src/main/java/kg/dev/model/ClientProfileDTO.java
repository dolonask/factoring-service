package kg.dev.model;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper=false)
public class ClientProfileDTO extends BaseProfileDTO{
    private List<UserMkkDTOLimits> creditLimits;
}
