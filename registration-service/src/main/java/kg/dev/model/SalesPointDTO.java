package kg.dev.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SalesPointDTO {
    private Long id;
    private String name;
    private ClientDTO client;
    private AddressDTO address;
    private SpecDTO spec;
}
