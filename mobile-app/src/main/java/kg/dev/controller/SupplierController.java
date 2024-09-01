package kg.dev.controller;


import kg.dev.commonmodel.PageResponse;
import kg.dev.entities.enums.FactoringApplicationStatus;
import kg.dev.manager.FactoringApplicationManager;
import kg.dev.manager.ProfileManager;
import kg.dev.manager.SalesPointManager;
import kg.dev.model.BaseProfileDTO;
import kg.dev.model.FactoringApplicationDTO;
import kg.dev.model.RequestType;
import kg.dev.model.SalesPointDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Контроллер для поставщика
 * Создание заявки на факторинг
 * Поиск торговых точек
 * Получения списка заявки на факторинг
 * */

@RestController
@RequestMapping("/api/v1/supplier")
@RequiredArgsConstructor
public class SupplierController {

    private final FactoringApplicationManager manager;
    private final SalesPointManager salesPointManager;
    private final ProfileManager profileManager;

    @PostMapping("/factoring-application/create")
    public ResponseEntity<?> createFactoringApplication(@RequestBody FactoringApplicationDTO factoringApplication) {
        return manager.createApplication(factoringApplication);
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
                .getFactoringApplicationsByDateAndStatus(startDate, endDate, statuses, pageable, RequestType.SUPPLIER);

        return ResponseEntity.ok(applications);
    }

    @GetMapping("/sales-point/search")
    public ResponseEntity<PageResponse<SalesPointDTO>> search(@RequestParam(required = false, value = "searchPhrase", defaultValue = "") String searchParam, @RequestParam(required = false, value = "page", defaultValue = "0") int page,
                                                              @RequestParam(required = false , value = "size", defaultValue = "10") int size){
        return salesPointManager.search(searchParam, page, size);
    }

    @GetMapping("/factoring-application/{factoringApplicationId}")
    public ResponseEntity<FactoringApplicationDTO> findById(@PathVariable Long factoringApplicationId){
        return manager.fetchById(factoringApplicationId, RequestType.SUPPLIER);
    }

    @GetMapping("/profile")
    public ResponseEntity<BaseProfileDTO> getProfile(){
        return profileManager.getBaseProfile();
    }
}
