package kg.dev.repository;

import kg.dev.entities.MkkEmployee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MkkEmployeeRepository extends JpaRepository<MkkEmployee, Long> {

    List<MkkEmployee> findAllByUserIdInAndDeletedAtIsNullAndIsActiveTrue(List<Long> userIds);

    Optional<MkkEmployee> findByUserIdAndDeletedAtIsNullAndIsActive(Long userId, boolean active);
}
