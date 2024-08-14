package kg.dev.controller;

import kg.dev.model.FactoringApplicationDTO;
import kg.dev.service.FactoringApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@ResponseStatus
@RequestMapping("/api/v1/factoring-applications")
@RequiredArgsConstructor
public class FactoringApplicationController {

  /*  private final FactoringApplicationService service;

    @GetMapping
    public List<FactoringApplicationDTO> getAllApplications() {
        return service.getAllApplications();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FactoringApplicationDTO> getApplicationById(@PathVariable Long id) {
        FactoringApplicationDTO application = service.getApplicationById(id);
        return ResponseEntity.ok(application);
    }

  *//*  @PostMapping
    public FactoringApplicationDTO createApplication(@RequestBody FactoringApplicationDTO application) {
        return service.createApplication(application);
    }*//*

    @PutMapping("/{id}")
    public ResponseEntity<FactoringApplicationDTO> updateApplication(@PathVariable Long id,
                                                                     @RequestBody FactoringApplicationDTO applicationDetails) {
        FactoringApplicationDTO updatedApplication = service.updateApplication(id, applicationDetails);
        return ResponseEntity.ok(updatedApplication);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteApplication(@PathVariable Long id) {
        service.deleteApplication(id);
        return ResponseEntity.noContent().build();
    }*/
}
