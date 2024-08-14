package kg.dev.service;

import kg.dev.entities.FactoringApplicationHistory;
import kg.dev.entities.enums.FactoringApplicationStatus;
import kg.dev.repository.FactoringApplicationHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FactoringApplicationHistoryService {

    private final FactoringApplicationHistoryRepository factoringApplicationHistoryRepository;

    public FactoringApplicationHistory create(FactoringApplicationStatus currentStatus, FactoringApplicationStatus nextStatus, Long factoringApplicationId, Long currentUserId){
        FactoringApplicationHistory factoringApplicationHistory = new FactoringApplicationHistory();
        factoringApplicationHistory.setFactoringApplicationId(factoringApplicationId);
        factoringApplicationHistory.setCreatedBy(currentUserId);
        factoringApplicationHistory.setChangedFrom(currentStatus);
        factoringApplicationHistory.setChangedTo(nextStatus);
        factoringApplicationHistoryRepository.save(factoringApplicationHistory);

        return factoringApplicationHistory;
    }
}
