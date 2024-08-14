package kg.dev.service;

import kg.dev.entities.FactoringApplication;
import kg.dev.exception.ResourceNotFoundException;
import kg.dev.repository.FactoringApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FactoringApplicationService {
    private final FactoringApplicationRepository repository;
    private final FactoringApplicationRepository factoringApplicationRepository;

    @Autowired
    public FactoringApplicationService(FactoringApplicationRepository repository, FactoringApplicationRepository factoringApplicationRepository) {
        this.repository = repository;
        this.factoringApplicationRepository = factoringApplicationRepository;
    }


    public FactoringApplication save(FactoringApplication entity) {
        return factoringApplicationRepository.save(entity);
    }

    public FactoringApplication fetchById(Long factoringApplicationId) {
        return factoringApplicationRepository.findById(factoringApplicationId).orElseThrow(()-> new ResourceNotFoundException(HttpStatus.NOT_FOUND.value(), "Заявка не найдена"));
    }
}
