package kg.dev.controller;

import kg.dev.commonmodel.PageResponse;
import kg.dev.entities.enums.FactoringApplicationStatus;
import kg.dev.manager.FactoringApplicationManager;
import kg.dev.manager.ProfileManager;
import kg.dev.manager.SalesPointManager;
import kg.dev.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/client")
@RequiredArgsConstructor
public class ClientController {

    private final FactoringApplicationManager manager;
    private final ProfileManager profileManager;
    private final SalesPointManager salesPointManager;

    @PostMapping("/factoring-application/confirm")
    public ResponseEntity<FactoringApplicationDTO> confirmFactoringApplication(@RequestBody ClientApplicationConfirmDTO confirmDTO){
        return manager.confirmApplication(confirmDTO);
    }

    @PostMapping("/factoring-application/configure")
    public ResponseEntity<FactoringApplicationDTO> configureFactoringApplication(@RequestBody ClientApplicationConfirmDTO confirmDTO){
     return manager.configureApplication(confirmDTO);
    }

    @GetMapping("/factoring-application")
    public ResponseEntity<PageResponse<FactoringApplicationDTO>> getFactoringApplications(
            @RequestParam(required = false, value = "startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam(required = false, value = "endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @RequestParam(value = "statuses", required = false) List<FactoringApplicationStatus> statuses,
            @RequestParam(required = false, value = "page", defaultValue = "0") int page,
            @RequestParam(required = false , value = "size", defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);

        PageResponse<FactoringApplicationDTO> applications = manager
                .getFactoringApplicationsByClientIdDateAndStatus(startDate, endDate, statuses, pageable, RequestType.CLIENT);

        return ResponseEntity.ok(applications);
    }

    @GetMapping("/profile")
    public ResponseEntity<ClientProfileDTO> getProfile(){
        return profileManager.getProfile();
    }

    @PostMapping("/factoring-application/reject")
    public ResponseEntity<FactoringApplicationDTO> cancelFactoringApplication(@RequestBody ClientApplicationConfirmDTO confirmDTO){
        return  manager.cancel(confirmDTO.getFactoringApplicationId());
    }

    @GetMapping("/factoring-application/{factoringApplicationId}")
    public ResponseEntity<FactoringApplicationDTO> findById(@PathVariable Long factoringApplicationId){
        return manager.fetchById(factoringApplicationId, RequestType.CLIENT);
    }

    @GetMapping("/sales-point")
    public ResponseEntity<PageResponse<SalesPointDTO>> getSalesPoints(@RequestParam(required = false, value = "page", defaultValue = "0") int page,
                                                                      @RequestParam(required = false, value = "size", defaultValue = "10") int size) {
        return salesPointManager.fetchClientSalesPoints(page, size);
    }

}
