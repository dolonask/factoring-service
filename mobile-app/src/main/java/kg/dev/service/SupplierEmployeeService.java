package kg.dev.service;

import kg.dev.entities.SupplierEmployee;
import kg.dev.exception.SupplierEmployeeException;
import kg.dev.repository.SupplierEmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SupplierEmployeeService {

    private final SupplierEmployeeRepository supplierEmployeeRepository;


    public SupplierEmployee fetchCurrentEmployeeCompany(Long currentUserId) {
        return supplierEmployeeRepository.findByUserIdAndDeletedAtIsNullAndIsActive(currentUserId, true).orElseThrow(() -> new SupplierEmployeeException(HttpStatus.CONFLICT.value(), "Нет действующей привязки к компании"));
    }
}
