package kg.dev.service;

import kg.dev.commonmodel.PageResponse;
import kg.dev.entities.*;
import kg.dev.entities.enums.RoleName;
import kg.dev.exceptions.EmployeeException;
import kg.dev.exceptions.EntityNotFoundException;
import kg.dev.mapper.SupplierEmployeeMapper;
import kg.dev.commonmodel.EmployeeDTO;
import kg.dev.mapper.UserMapper;
import kg.dev.model.SupplierEmployeeDTO;
import kg.dev.repository.SupplierEmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SupplierEmployeeService {

    private final UserService userService;
    private final SupplierEmployeeRepository supplierEmployeeRepository;
    private final SupplierService supplierService;

    public ResponseEntity<EmployeeDTO> createEmployee(EmployeeDTO employeeDTO) {
        User user = userService.fetchOrCreate(employeeDTO.getUsername(), null, employeeDTO.getName(), employeeDTO.getEmail(), RoleName.SUPPLIER_SPEC, null);
        Optional<SupplierEmployee> activeUserOptional = supplierEmployeeRepository.findByUserIdAndDeletedAtIsNullAndIsActive(user.getId(), true);
        if (activeUserOptional.isPresent()) {
            SupplierEmployee supplierEmployee = activeUserOptional.get();
            if (supplierEmployee.getSupplierId().equals(employeeDTO.getOrganizationId())) {
                throw new EmployeeException(HttpStatus.ALREADY_REPORTED.value(), "Данный специалист уже привязан к компании");
            }
            throw new EmployeeException(HttpStatus.UNPROCESSABLE_ENTITY.value(), "Данный сотрудник работает в другой компании");
        }
        SupplierEmployee supplierEmployee = new SupplierEmployee();
        supplierEmployee.setUserId(user.getId());
        supplierEmployee.setSupplierId(employeeDTO.getOrganizationId());
        supplierEmployee.setName(employeeDTO.getName());
        supplierEmployee.setEmail(employeeDTO.getEmail());
        supplierEmployee.setUsername(employeeDTO.getUsername());

        supplierEmployeeRepository.save(supplierEmployee);

        return ResponseEntity.ok(SupplierEmployeeMapper.toDto(supplierEmployee));
    }

    public ResponseEntity<SupplierEmployeeDTO> createEmployees(SupplierEmployeeDTO supplierEmployeeDTO) {
        Supplier supplier = supplierService.findById(supplierEmployeeDTO.getOrganizationId());
        List<User> users = userService.fetchOrCreateBatch(supplierEmployeeDTO.getEmployees(), RoleName.SUPPLIER_SPEC);

        List<SupplierEmployee> existingEmployees = supplierEmployeeRepository.findAllByUserIdInAndDeletedAtIsNullAndIsActiveTrue(users.stream().map(User::getId).collect(Collectors.toList()));
        Set<Long> existingUserIds = existingEmployees.stream().map(SupplierEmployee::getUserId).collect(Collectors.toSet());

        List<SupplierEmployee> employeesToSave = new ArrayList<>();

        for (User user : users) {
            if (!existingUserIds.contains(user.getId())) {
                SupplierEmployee supplierEmployee = new SupplierEmployee();
                supplierEmployee.setSupplierId(supplier.getId());
                supplierEmployee.setUserId(user.getId());
                supplierEmployee.setIsActive(true);
                employeesToSave.add(supplierEmployee);
            }
        }

        if (!employeesToSave.isEmpty()) {
            supplierEmployeeRepository.saveAll(employeesToSave);
            List<EmployeeDTO> createdEmployees = employeesToSave.stream().map(SupplierEmployeeMapper::toDto).collect(Collectors.toList());
            supplierEmployeeDTO.setEmployees(createdEmployees);
            return ResponseEntity.ok(supplierEmployeeDTO);
        }
        return ResponseEntity.ok(supplierEmployeeDTO);

    }

    public ResponseEntity<EmployeeDTO> updateEmployee(EmployeeDTO employeeDTO) {
        Optional<User> optionalUser = userService.findById(employeeDTO.getUserId());

        if (!optionalUser.isPresent()) {
            throw new EntityNotFoundException(HttpStatus.CONTINUE.value(), "Пользователь не найден");
        }

        User user = optionalUser.get();

        if (!user.getUsername().equals(employeeDTO.getUsername())) {
            checkUniqueUser(employeeDTO.getUsername());
        }

        user.setUsername(employeeDTO.getUsername());
        user.setEmail(employeeDTO.getEmail());
        user.setName(employeeDTO.getName());

        userService.save(user);

        return ResponseEntity.ok(employeeDTO);
    }

    private void checkUniqueUser(String username) {
        Optional<User> existingOne = userService.findByUsername(username);
        if (existingOne.isPresent()){
            throw new EmployeeException(HttpStatus.CONFLICT.value(), "Пользователь с номером:" + username + "уже существует");
        }
    }

    public ResponseEntity<PageResponse<EmployeeDTO>> searchEmployees(Long supplierId, String searchParam, Boolean isActive, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        Page<EmployeeDTO> employeePage = supplierEmployeeRepository.searchEmployees(supplierId, searchParam, isActive, pageable);

        return ResponseEntity.ok(PageResponse.<EmployeeDTO>builder()
                .totalElements(employeePage.getTotalElements())
                .totalPages(employeePage.getTotalPages())
                .currentPage(employeePage.getNumber())
                .size(employeePage.getSize())
                .content(employeePage.getContent())
                .build());
    }
}

