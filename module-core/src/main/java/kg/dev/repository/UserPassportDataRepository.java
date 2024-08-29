package kg.dev.repository;

import kg.dev.entities.UserPassportData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserPassportDataRepository extends JpaRepository<UserPassportData, Long> {
    Optional<UserPassportData> findFirstByUserIdOrderByCreatedAtDesc(Long userId);
}
