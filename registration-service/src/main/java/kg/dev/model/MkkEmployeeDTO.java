package kg.dev.model;

import lombok.Data;

import java.util.List;

@Data
public class MkkEmployeeDTO {
    private Long organizationId;
    private List<EmployeeDTO> employees;
}
