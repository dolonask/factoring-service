package kg.dev.service;

import kg.dev.entities.UserPassportData;
import kg.dev.repository.UserPassportDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserPassportDataService {

    private final UserPassportDataRepository userPassportDataRepository;

    public Optional<UserPassportData> findByUserId(Long userId) {
        return userPassportDataRepository.findFirstByUserIdOrderByCreatedAtDesc(userId);
    }

    public void save(UserPassportData userPassportData) {
        userPassportDataRepository.save(userPassportData);
    }
}
