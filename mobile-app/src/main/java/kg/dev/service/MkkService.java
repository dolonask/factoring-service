package kg.dev.service;

import kg.dev.entities.Mkk;
import kg.dev.exception.ResourceNotFoundException;
import kg.dev.repository.MkkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MkkService {
    private final MkkRepository mkkRepository;

    public Mkk fetchById(Long id) {
        return mkkRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException(HttpStatus.NOT_FOUND.value(), "Микрокредитная компания не найдена"));
    }
}
