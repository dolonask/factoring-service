package kg.dev.mapper;

import kg.dev.entities.FactoringApplication;
import kg.dev.entities.FactoringApplicationGood;
import kg.dev.model.FactoringApplicationDTO;
import kg.dev.model.GoodsDTO;

import java.util.List;
import java.util.stream.Collectors;


public class FactoringApplicationMapper {

    public static FactoringApplicationDTO toDTO(FactoringApplication entity, List<FactoringApplicationGood> goods) {
        if (entity == null) {
            return null;
        }

        FactoringApplicationDTO dto = new FactoringApplicationDTO();
        dto.setId(entity.getId());
        dto.setStatus(entity.getActualStatus().name());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setAmount(entity.getAmount());

        if (goods != null) {
            List<GoodsDTO> goodDtos = goods.stream()
                    .map(GoodsMapper::toDTO)
                    .collect(Collectors.toList());
            dto.setGoods(goodDtos);
        }

        if (entity.getSalesPoint() != null) {
            dto.setSalesPoint(SalesPointMapper.toDTO(entity.getSalesPoint()));
        }
        return dto;
    }

    public static FactoringApplication toEntity(FactoringApplicationDTO dto) {
        if (dto == null) {
            return null;
        }
        FactoringApplication entity = new FactoringApplication();
        entity.setId(dto.getId());
        entity.setCreatedAt(dto.getCreatedAt());
        entity.setUpdatedAt(dto.getUpdatedAt());
        entity.setAmount(dto.getAmount());
        if (dto.getGoods() != null) {
            List<FactoringApplicationGood> goodsEntities = dto.getGoods().stream()
                    .map(GoodsMapper::toEntity)
                    .collect(Collectors.toList());
            entity.setGoods(goodsEntities);
        }
        if (dto.getSalesPoint() != null) {
            entity.setSalesPoint(SalesPointMapper.toEntity(dto.getSalesPoint()));
        }
        return entity;
    }
}
