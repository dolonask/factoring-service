package kg.dev.mapper;

import kg.dev.entities.Region;
import kg.dev.model.RegionDTO;

public class RegionMapper {
    // Convert Region entity to RegionDTO
    public static RegionDTO toDto(Region region) {
        if (region == null) {
            return null;
        }
        return new RegionDTO(region.getId(), region.getName());
    }

    // Convert RegionDTO to Region entity
    public static Region toEntity(RegionDTO regionDTO) {
        if (regionDTO == null) {
            return null;
        }
        Region region = new Region();
        region.setId(regionDTO.getId());
        region.setName(regionDTO.getName());
        return region;
    }
}
