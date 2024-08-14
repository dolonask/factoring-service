package kg.dev.controller;


import kg.dev.manager.FactoringApplicationManager;
import kg.dev.model.ClientApplicationConfirmDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/client")
public class ClientController {

    private FactoringApplicationManager factoringApplicationManager;

    @PostMapping("/factoring-application/confirm")
    public ResponseEntity<?> confirmFactoringApplication(@RequestBody ClientApplicationConfirmDTO confirmDTO){
        return factoringApplicationManager.confirmApplication(confirmDTO);
    }

    @PostMapping("/factoring-application/configure")
    public ResponseEntity<?> configureFactoringApplication(@RequestBody ClientApplicationConfirmDTO confirmDTO){
     return factoringApplicationManager.configureApplication(confirmDTO);
    }
}
