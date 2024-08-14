package kg.dev.service;

import kg.dev.entities.SupplierEmployee;
import kg.dev.entities.User;
import kg.dev.entities.enums.RoleName;
import kg.dev.exceptions.EmployeeException;
import kg.dev.mapper.SupplierEmployeeMapper;
import kg.dev.model.EmployeeDTO;
import kg.dev.repository.SupplierEmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SupplierEmployeeService {

    private final UserService userService;
    private final SupplierEmployeeRepository supplierEmployeeRepository;

    public ResponseEntity<?> createEmployee(EmployeeDTO employeeDTO) {
        User user = userService.fetchOrCreate(employeeDTO.getUsername(), employeeDTO.getPassword(), employeeDTO.getName(), employeeDTO.getEmail(), RoleName.SUPPLIER_SPEC);
        Optional<SupplierEmployee> activeUserOptional = supplierEmployeeRepository.findByUserIdAndDeletedAtIsNullAndIsActive(user.getId(), true);
        if (activeUserOptional.isPresent()){
            SupplierEmployee supplierEmployee = activeUserOptional.get();
            if (supplierEmployee.getSupplierId().equals(employeeDTO.getOrganizationId())){
                throw new EmployeeException(HttpStatus.ALREADY_REPORTED.value(), "Данный специалист уже привязан к компании");
            }
            throw new EmployeeException(HttpStatus.UNPROCESSABLE_ENTITY.value(), "Данный сотрудник работает в другой компании");
        }
        SupplierEmployee supplierEmployee = new SupplierEmployee();
        supplierEmployee.setUserId(user.getId());
        supplierEmployee.setSupplierId(employeeDTO.getOrganizationId());

        supplierEmployeeRepository.save(supplierEmployee);

        return ResponseEntity.ok(SupplierEmployeeMapper.toDto(supplierEmployee, user));
    }
}
