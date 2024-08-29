package kg.dev.mapper;

import kg.dev.entities.SupplierEmployee;
import kg.dev.entities.User;
import kg.dev.model.EmployeeDTO;

public class SupplierEmployeeMapper {

    public static SupplierEmployee toEntity(EmployeeDTO dto) {
        if (dto == null) {
            return null;
        }

        SupplierEmployee supplierEmployee = new SupplierEmployee();
        supplierEmployee.setId(dto.getId());
        supplierEmployee.setUserId(dto.getUserId());
        supplierEmployee.setSupplierId(dto.getOrganizationId());
        supplierEmployee.setCreatedAt(dto.getCreatedAt());
        supplierEmployee.setUpdatedAt(dto.getUpdatedAt());
        supplierEmployee.setDeletedAt(dto.getDeletedAt());
        supplierEmployee.setIsActive(dto.isActive());

        return supplierEmployee;
    }

    public static EmployeeDTO toDto(SupplierEmployee entity) {
        if (entity == null) {
            return null;
        }

        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setId(entity.getId());
        employeeDTO.setUserId(entity.getUserId());
        employeeDTO.setOrganizationId(entity.getSupplierId());
        employeeDTO.setCreatedAt(entity.getCreatedAt());
        employeeDTO.setUpdatedAt(entity.getUpdatedAt());
        employeeDTO.setDeletedAt(entity.getDeletedAt());
        employeeDTO.setActive(entity.getIsActive());
        employeeDTO.setUsername(entity.getUsername());
        employeeDTO.setEmail(entity.getEmail());
        employeeDTO.setName(entity.getName());

        return employeeDTO;
    }
}
