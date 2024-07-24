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
    private String city;
    private String location;
    private String street;
    private String houseNumber;
    private String latLon;
    private Long userId;
}
