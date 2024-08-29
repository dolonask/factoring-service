package kg.dev.model;

import lombok.Data;

import java.util.List;

@Data
public class SupplierEmployeeDTO {
    private Long organizationId;
    private List<EmployeeDTO> employees;
}
