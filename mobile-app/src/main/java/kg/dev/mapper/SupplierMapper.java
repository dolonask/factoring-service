package kg.dev.mapper;

import kg.dev.entities.Supplier;
import kg.dev.model.SupplierDTO;

public class SupplierMapper {

    public static SupplierDTO toDto(Supplier supplier) {
        SupplierDTO supplierDto = new SupplierDTO();
        supplierDto.setId(supplier.getId());
        supplierDto.setName(supplier.getName());
        return supplierDto;
    }
}
