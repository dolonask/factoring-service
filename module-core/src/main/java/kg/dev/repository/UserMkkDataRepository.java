package kg.dev.repository;

import kg.dev.entities.UserMkkData;
import kg.dev.entities.enums.UserMkkDataStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserMkkDataRepository extends JpaRepository<UserMkkData, Long> {
    Optional<UserMkkData> findByUserIdAndMkkIdAndActualStatus(Long userId, Long mkkId, UserMkkDataStatus actualStatus);
}
