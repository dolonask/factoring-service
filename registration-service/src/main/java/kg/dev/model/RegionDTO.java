package kg.dev.model;

import lombok.Data;

@Data
public class RegionDTO {
    private Long id;
    private String name;

    public RegionDTO() {
    }

    public RegionDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
