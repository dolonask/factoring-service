package kg.dev.mapper;

import kg.dev.entities.FactoringApplicationGood;
import kg.dev.model.GoodsDTO;

public class GoodsMapper {
    public static GoodsDTO toDTO(FactoringApplicationGood entity) {
        if (entity == null) {
            return null;
        }

        GoodsDTO dto = new GoodsDTO();
        dto.setId(entity.getId() != null ? entity.getId() : null);
        dto.setName(entity.getName());
        dto.setPosition(entity.getPosition());
        dto.setQuantity(entity.getQuantity());
        dto.setPrice(entity.getPrice());
        dto.setAmount(entity.getAmount());
        return dto;
    }

    public static FactoringApplicationGood toEntity(GoodsDTO dto) {
        if (dto == null) {
            return null;
        }

        FactoringApplicationGood entity = new FactoringApplicationGood();
        if (dto.getId() != null) {
            entity.setId(dto.getId());
        }
        entity.setName(dto.getName());
        entity.setPosition(dto.getPosition());
        entity.setQuantity(dto.getQuantity());
        entity.setPrice(dto.getPrice());
        entity.setAmount(dto.getAmount());
        return entity;
    }
}
