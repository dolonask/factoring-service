package kg.dev.controller;

import kg.dev.model.EmployeeDTO;
import kg.dev.model.MkkDto;
import kg.dev.model.MkkEmployeeDTO;
import kg.dev.service.MkkEmployeeService;
import kg.dev.service.MkkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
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
//    @PreAuthorize("hasAuthority('VIEW_USERS')")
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
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MkkDto> getMkkById(@PathVariable Long id) {
        MkkDto mkkDto = mkkService.getMkkById(id);
        if (mkkDto != null) {
            return ResponseEntity.ok(mkkDto);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<Page<MkkDto>> getAllMkks(@RequestParam int page, @RequestParam int size) {
        Page<MkkDto> mkks = mkkService.getAllMkks(page, size);
        return ResponseEntity.ok(mkks);
    }

    @PostMapping("/employees")
    public ResponseEntity<?> createEmployees(@RequestBody MkkEmployeeDTO employeeDTO) {
        return mkkEmployeeService.createEmployees(employeeDTO);
    }

    @PostMapping("/employee")
    public ResponseEntity<?> createEmployee(@RequestBody EmployeeDTO employeeDTO){
        return mkkEmployeeService.createEmployee(employeeDTO);
    }
}
