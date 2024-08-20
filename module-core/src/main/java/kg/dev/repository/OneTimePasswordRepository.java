package kg.dev.repository;

import kg.dev.entities.OneTimePassword;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OneTimePasswordRepository extends JpaRepository<OneTimePassword, Long> {
    Optional<OneTimePassword> findByUsernameAndStatus(String username, OneTimePassword.OtpStatus status);
    Optional<OneTimePassword> findByFactoringApplicationIdAndStatus(Long factoringApplicationId, OneTimePassword.OtpStatus status);
    Optional<OneTimePassword> findByUserIdAndStatus(Long userId, OneTimePassword.OtpStatus status);
}
