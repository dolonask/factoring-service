package kg.dev.repository;

import kg.dev.entities.MkkEmployee;
import kg.dev.entities.SupplierEmployee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SupplierEmployeeRepository extends JpaRepository<SupplierEmployee, Long> {
    Optional<SupplierEmployee> findByUserIdAndDeletedAtIsNullAndIsActive(Long employeeId, Boolean isActive);

    List<SupplierEmployee> findAllByUserIdInAndDeletedAtIsNullAndIsActiveTrue(List<Long> userIds);
}
