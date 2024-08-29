package kg.dev.controller;

import kg.dev.model.EmployeeDTO;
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
    public ResponseEntity<?> createEmployee(@RequestBody EmployeeDTO employeeDTO){
        return supplierEmployeeService.createEmployee(employeeDTO);
    }

    @PostMapping("/create/employees")
    public ResponseEntity<?> createEmployees(@RequestBody SupplierEmployeeDTO supplierEmployeeDTO){
        return supplierEmployeeService.createEmployees(supplierEmployeeDTO);
    }
}