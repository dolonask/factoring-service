package kg.dev.mapper;

import kg.dev.entities.MkkEmployee;
import kg.dev.entities.SupplierEmployee;
import kg.dev.entities.User;
import kg.dev.model.EmployeeDTO;

public class MkkEmployeeMapper {

    public static MkkEmployee toEntity(EmployeeDTO dto) {
        if (dto == null) {
            return null;
        }

        MkkEmployee mkkEmployee = new MkkEmployee();
        mkkEmployee.setId(dto.getId());
        mkkEmployee.setUserId(dto.getUserId());
        mkkEmployee.setMkkId(dto.getOrganizationId());
        mkkEmployee.setCreatedAt(dto.getCreatedAt());
        mkkEmployee.setUpdatedAt(dto.getUpdatedAt());
        mkkEmployee.setDeletedAt(dto.getDeletedAt());
        mkkEmployee.setIsActive(dto.isActive());

        return mkkEmployee;
    }

    public static EmployeeDTO toDto(MkkEmployee entity) {
        if (entity == null) {
            return null;
        }

        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setId(entity.getId());
        employeeDTO.setUserId(entity.getUserId());
        employeeDTO.setOrganizationId(entity.getMkkId());
        employeeDTO.setCreatedAt(entity.getCreatedAt());
        employeeDTO.setUpdatedAt(entity.getUpdatedAt());
        employeeDTO.setDeletedAt(entity.getDeletedAt());
        employeeDTO.setActive(entity.getIsActive());
        employeeDTO.setUsername(entity.getUsername());
        employeeDTO.setEmail(entity.getEmail());

        return employeeDTO;
    }
}
