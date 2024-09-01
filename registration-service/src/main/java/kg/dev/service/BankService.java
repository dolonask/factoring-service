package kg.dev.service;

import kg.dev.model.BankDTO;
import kg.dev.repository.BankRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BankService {

    private final BankRepository bankRepository;

    public ResponseEntity<List<BankDTO>> fetchAll() {
        return ResponseEntity.ok(bankRepository.findAllByIsActive(true).stream().map(bk -> new BankDTO(bk.getId(), bk.getName())).toList());
    }
}
