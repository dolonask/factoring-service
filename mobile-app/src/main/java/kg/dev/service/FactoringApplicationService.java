package kg.dev.service;

import kg.dev.entities.FactoringApplication;
import kg.dev.entities.enums.FactoringApplicationStatus;
import kg.dev.exception.ResourceNotFoundException;
import kg.dev.repository.FactoringApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FactoringApplicationService {

    private final FactoringApplicationRepository factoringApplicationRepository;


    public FactoringApplication save(FactoringApplication entity) {
        return factoringApplicationRepository.save(entity);
    }

    public FactoringApplication fetchById(Long factoringApplicationId) {
        return factoringApplicationRepository.findById(factoringApplicationId).orElseThrow(()-> new ResourceNotFoundException(HttpStatus.NOT_FOUND.value(), "Заявка не найдена"));
    }

    public Page<FactoringApplication> findAll(Long currentUserId, LocalDateTime startDate, LocalDateTime endDate, List<FactoringApplicationStatus> statuses, Pageable pageable) {
        return factoringApplicationRepository.findAllByCriteria(currentUserId, startDate, endDate, statuses, pageable);
    }

    public Page<FactoringApplication> findAllByClientId(Long currentUserId, LocalDateTime startDate, LocalDateTime endDate, List<FactoringApplicationStatus> statuses, Pageable pageable) {
        return factoringApplicationRepository.findAllByOwnerId(currentUserId, startDate, endDate, statuses, pageable);
    }
}
