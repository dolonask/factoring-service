package kg.dev.controller;

import io.swagger.v3.oas.annotations.Operation;
import kg.dev.commonmodel.PageResponse;
import kg.dev.commonmodel.EmployeeDTO;
import kg.dev.model.MkkDto;
import kg.dev.model.MkkEmployeeDTO;
import kg.dev.service.MkkEmployeeService;
import kg.dev.service.MkkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mkk")
public class MkkController {

    @Autowired
    private MkkService mkkService;

    @Autowired
    private MkkEmployeeService mkkEmployeeService;

    @PostMapping
    public ResponseEntity<MkkDto> createMkk(@RequestBody MkkDto mkkDto) {
        MkkDto createdMkk = mkkService.createMkk(mkkDto);
        return ResponseEntity.ok(createdMkk);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MkkDto> updateMkk(@PathVariable Long id, @RequestBody MkkDto mkkDto) {
        MkkDto updatedMkk = mkkService.updateMkk(id, mkkDto);
        if (updatedMkk != null) {
            return ResponseEntity.ok(updatedMkk);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMkk(@PathVariable Long id) {
        mkkService.deleteMkk(id);
        return ResponseEntity.ok().build();
    }

    @Operation(
            summary = "Get mkk by id",
            description = "получение по айди мкк для просмотра детальной информации и редактирования"
    )
    @GetMapping("/{id}")
    public ResponseEntity<MkkDto> getMkkById(@PathVariable Long id) {
        MkkDto mkkDto = mkkService.getMkkById(id);
        if (mkkDto != null) {
            return ResponseEntity.ok(mkkDto);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<PageResponse<MkkDto>> getAllMkks(@RequestParam int page, @RequestParam int size) {
        return mkkService.getAllMkks(page, size);
    }

    @Operation(
            summary = "Create employees batch",
            description = "Эндпоинт для создания сотрудников МКК оптом"
    )
    @PostMapping("/employees")
    public ResponseEntity<?> createEmployees(@RequestBody MkkEmployeeDTO employeeDTO) {
        return mkkEmployeeService.createEmployees(employeeDTO);
    }

    @Operation(summary = "Create a single employee",
            description = "Эндпоинт для добавления сотрудника"
    )
    @PostMapping("/employee")
    public ResponseEntity<?> createEmployee(@RequestBody EmployeeDTO employeeDTO){
        return mkkEmployeeService.createEmployee(employeeDTO);
    }


    @Operation(
            summary = "List and Search MKKs",
            description = "АПИ для поиска и получения списка МКК, searchParam можно не передавать тогда будет возвращать по умолчанию")
    @GetMapping("/search")
    public ResponseEntity<PageResponse<MkkDto>> searchMkks(
            @RequestParam(required = false) String searchParam,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return mkkService.searchMkks(searchParam, page, size);
    }

    @Operation(
            summary = "Получение списка сотрудников МКК с пагинацией",
             description = "Есть возможность поиска по имени, телефонуб возвращает только активных по умолчанию"
    )
    @GetMapping("/employees/search")
    public ResponseEntity<PageResponse<EmployeeDTO>> searchEmployees(@RequestParam(required = true) Long mkkId,
                                                                     @RequestParam(required = false) String searchParam,
                                                                     @RequestParam(required = false, defaultValue = "true") Boolean isActive,
                                                                     @RequestParam(defaultValue = "0") int page,
                                                                     @RequestParam(defaultValue = "10") int size){
        return mkkEmployeeService.searchEmployees(mkkId, searchParam, isActive, page, size);
    }

    @PutMapping("/update/employee")
    public ResponseEntity<EmployeeDTO> updateEmployee(@RequestBody EmployeeDTO employeeDTO){
        return mkkEmployeeService.updateEmployee(employeeDTO);
    }

    @DeleteMapping("/employee/delete/{employeeId}")
    public ResponseEntity<EmployeeDTO> deleteEmployee(@PathVariable Long employeeId){
        return mkkEmployeeService.deleteUser(employeeId);
    }
}
