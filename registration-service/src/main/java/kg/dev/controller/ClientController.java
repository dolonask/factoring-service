package kg.dev.controller;

import kg.dev.model.ClientDTO;
import kg.dev.model.ClientMkkDTO;
import kg.dev.model.ClientSalesPointDTO;
import kg.dev.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController("/api/v1/client")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;


    @PostMapping("/create")
    public ResponseEntity<ClientDTO> createClient(@RequestBody ClientDTO clientDTO){
        return clientService.save(clientDTO);
    }

    @PostMapping("/mkk/bind")
    public ResponseEntity<ClientMkkDTO> bindClient(@RequestBody ClientMkkDTO clientMkkDTO){
        return clientService.bindMkks(clientMkkDTO);
    }

    @PostMapping("/sales-point/bind")
    public ResponseEntity<ClientSalesPointDTO> bindSalePoints(@RequestBody ClientSalesPointDTO clientSalesPointDTO){
        return clientService.bindSalesPoints(clientSalesPointDTO);
    }
}
