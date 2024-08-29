package kg.dev.model;

import lombok.Data;

@Data
public class AddressDTO {
    private RegionDTO region;
    private String location;
    private String street;
    private String houseNumber;
    private String address;
}
