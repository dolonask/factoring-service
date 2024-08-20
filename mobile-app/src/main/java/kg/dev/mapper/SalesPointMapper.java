package kg.dev.mapper;

import kg.dev.entities.SalesPoint;
import kg.dev.model.SalesPointDTO;
import kg.dev.model.SearchSalesPointDTO;

public class SalesPointMapper {

    public static SalesPoint toEntity(SalesPointDTO dto) {
        if (dto == null) {
            return null;
        }
        SalesPoint entity = new SalesPoint();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        if (dto.getOwner() != null) {
            entity.setOwner(OwnerMapper.toEntity(dto.getOwner()));
        }
        return entity;
    }

    public static SalesPointDTO toDTO(SalesPoint entity) {
        if (entity == null) {
            return null;
        }
        SalesPointDTO dto = new SalesPointDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        if (entity.getOwner() != null) {
            dto.setOwner(OwnerMapper.toDTO(entity.getOwner()));
        }
        return dto;
    }
}
