package kg.dev.service;

import kg.dev.model.EmployeeDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class MkkEmployeeService {

    public ResponseEntity<?> createEmployee(EmployeeDTO employeeDTO) {
        return ResponseEntity.badRequest().body("Not implemented");
    }
}
