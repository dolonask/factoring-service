package kg.dev.controller;

import io.swagger.v3.oas.annotations.Operation;
import kg.dev.commonmodel.EmployeeDTO;
import kg.dev.commonmodel.PageResponse;
import kg.dev.model.SupplierDto;
import kg.dev.model.SupplierEmployeeDTO;
import kg.dev.service.SupplierEmployeeService;
import kg.dev.service.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


/**
 * Поставщик
 * */
@RestController
@RequestMapping("/api/supplier")
@RequiredArgsConstructor
public class SupplierController {

    private final SupplierService supplierService;
    private final SupplierEmployeeService supplierEmployeeService;

    @PostMapping
    public ResponseEntity<SupplierDto> createSupplier(@RequestBody SupplierDto supplierDto) {
        SupplierDto createdSupplier = supplierService.createSupplier(supplierDto);
        return ResponseEntity.ok(createdSupplier);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SupplierDto> updateSupplier(@PathVariable Long id, @RequestBody SupplierDto supplierDto) {
        SupplierDto updatedSupplier = supplierService.updateSupplier(id, supplierDto);
        if (updatedSupplier != null) {
            return ResponseEntity.ok(updatedSupplier);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSupplier(@PathVariable Long id) {
        supplierService.deleteSupplier(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SupplierDto> getSupplierById(@PathVariable Long id) {
        SupplierDto supplierDto = supplierService.getSupplierById(id);
        if (supplierDto != null) {
            return ResponseEntity.ok(supplierDto);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<Page<SupplierDto>> getAllSuppliers(@RequestParam int page, @RequestParam int size) {
        Page<SupplierDto> suppliers = supplierService.getAllSuppliers(page, size);
        return ResponseEntity.ok(suppliers);
    }

    @PostMapping("/create/employee")
    public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody EmployeeDTO employeeDTO){
        return supplierEmployeeService.createEmployee(employeeDTO);
    }

    @PostMapping("/create/employees")
    public ResponseEntity<SupplierEmployeeDTO> createEmployees(@RequestBody SupplierEmployeeDTO supplierEmployeeDTO){
        return supplierEmployeeService.createEmployees(supplierEmployeeDTO);
    }

    @PutMapping("/update/employee")
    public ResponseEntity<EmployeeDTO> updateEmployee(@RequestBody EmployeeDTO employeeDTO){
        return supplierEmployeeService.updateEmployee(employeeDTO);
    }

    @Operation(
            summary = "Получение списка сотрудников Поставщика с пагинацией",
            description = "Есть возможность поиска по имени, телефонуб возвращает только активных по умолчанию"
    )
    @GetMapping("/employees/search")
    public ResponseEntity<PageResponse<EmployeeDTO>> searchEmployees(@RequestParam(required = true) Long supplierId,
                                                                     @RequestParam(required = false) String searchParam,
                                                                     @RequestParam(required = false, defaultValue = "true") Boolean isActive,
                                                                     @RequestParam(defaultValue = "0") int page,
                                                                     @RequestParam(defaultValue = "10") int size){
        return supplierEmployeeService.searchEmployees(supplierId, searchParam, isActive, page, size);
    }
}