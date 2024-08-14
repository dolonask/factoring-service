package kg.dev.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalesPointDTO {
    private Long id;
    private String name;
    private OwnerDTO owner;
}
