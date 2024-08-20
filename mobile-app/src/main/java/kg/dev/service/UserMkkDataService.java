package kg.dev.service;

import kg.dev.entities.UserMkkData;
import kg.dev.entities.enums.UserMkkDataStatus;
import kg.dev.exception.ResourceNotFoundException;
import kg.dev.repository.UserMkkDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserMkkDataService {
    private final UserMkkDataRepository userMkkDataRepository;

    public UserMkkData findById(Long id) {
        return userMkkDataRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException(HttpStatus.NOT_FOUND.value(), "Отсуствуют привязка с микрокредитной компанией"));
    }

    public UserMkkData findByUserIdAndMkkId(Long userId, Long mkkId, UserMkkDataStatus userMkkDataStatus) {
        return userMkkDataRepository.findByUserIdAndMkkIdAndActualStatus(userId, mkkId, userMkkDataStatus).orElseThrow(()-> new ResourceNotFoundException(HttpStatus.NOT_FOUND.value(), "Отсутствует привязка клиента с кредитной организацией"));
    }

    public List<UserMkkData> findAllActiveByUserId(Long currentUserId) {
        return userMkkDataRepository.findAllByUserIdAndActualStatus(currentUserId, UserMkkDataStatus.ACTIVE);
    }
}
