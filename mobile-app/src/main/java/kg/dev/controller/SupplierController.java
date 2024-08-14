package kg.dev.controller;


import kg.dev.manager.FactoringApplicationManager;
import kg.dev.model.FactoringApplicationDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Контроллер для поставщика
 * Создание заявки на факторинг
 * Поиск торговых точек
 * Получения списка заявки на факторинг
 * */

@ResponseStatus
@RequestMapping("/api/v1/supplier")
@RequiredArgsConstructor
public class SupplierController {

    private final FactoringApplicationManager manager;

    @PostMapping("/factoring-application/create")
    public ResponseEntity<?> createFactoringApplication(@RequestBody FactoringApplicationDTO factoringApplication) {
        return manager.createApplication(factoringApplication);
    }
}
