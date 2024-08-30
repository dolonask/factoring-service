package kg.dev.mapper;

import kg.dev.entities.FactoringApplication;
import kg.dev.entities.FactoringApplicationGood;
import kg.dev.model.CreditDTO;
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

        if (entity.getCreditAmount() != null){
            CreditDTO creditDTO = new CreditDTO();
            creditDTO.setAmount(entity.getCreditAmount());
            creditDTO.setOverPaymentAmount(entity.getOverpayAmount());
            creditDTO.setStartDate(entity.getStartDateCredit());
            creditDTO.setEndDate(entity.getEndDateCredit());
            creditDTO.setDays(entity.getCreditPeriod());
            dto.setCredit(creditDTO);
        }

        if (goods != null && !goods.isEmpty()) {
            List<GoodsDTO> goodDtos = goods.stream()
                    .map(GoodsMapper::toDTO)
                    .collect(Collectors.toList());
            dto.setGoods(goodDtos);
        }

        if (entity.getSalesPoint() != null) {
            dto.setSalesPoint(SalesPointMapper.toDTO(entity.getSalesPoint()));
        }

        if (entity.getSupplier() != null){
            dto.setSupplier(SupplierMapper.toDto(entity.getSupplier()));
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
