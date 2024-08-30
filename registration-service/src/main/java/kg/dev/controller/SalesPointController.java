package kg.dev.controller;

import kg.dev.model.SalesPointDTO;
import kg.dev.service.SalesPointService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sales-point")
@CrossOrigin(origins = "*")
public class SalesPointController {

    private final SalesPointService salesPointService;

    @Autowired
    public SalesPointController(SalesPointService salesPointService) {
        this.salesPointService = salesPointService;
    }

    @PostMapping
    public ResponseEntity<SalesPointDTO> createSalesPoint(@RequestBody SalesPointDTO salesPointDTO) {
        SalesPointDTO created = salesPointService.createSalesPoint(salesPointDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SalesPointDTO> updateSalesPoint(@PathVariable Long id, @RequestBody SalesPointDTO salesPointDTO) {
        SalesPointDTO updated = salesPointService.updateSalesPoint(id, salesPointDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSalesPoint(@PathVariable Long id) {
        salesPointService.deleteSalesPoint(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalesPointDTO> getSalesPointById(@PathVariable Long id) {
        SalesPointDTO salesPointDTO = salesPointService.getSalesPointById(id);
        return ResponseEntity.ok(salesPointDTO);
    }

    @GetMapping
    public ResponseEntity<Page<SalesPointDTO>> searchSalesPoints(
            @RequestParam(required = false, defaultValue = "") String name,
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<SalesPointDTO> salesPoints = salesPointService.searchSalesPoints(name, pageable);
        return ResponseEntity.ok(salesPoints);
    }
}