package kg.dev.repository;

import kg.dev.commonmodel.EmployeeDTO;
import kg.dev.entities.MkkEmployee;
import kg.dev.entities.SupplierEmployee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SupplierEmployeeRepository extends JpaRepository<SupplierEmployee, Long> {
    Optional<SupplierEmployee> findByUserIdAndDeletedAtIsNullAndIsActive(Long employeeId, Boolean isActive);

    List<SupplierEmployee> findAllByUserIdInAndDeletedAtIsNullAndIsActiveTrue(List<Long> userIds);


    @Query("SELECT new kg.dev.commonmodel.EmployeeDTO(e.id, u.id, u.name, u.username, u.email, e.supplierId, e.createdAt, e.updatedAt, e.deletedAt, e.isActive) " +
            "FROM SupplierEmployee e " +
            "JOIN User u ON e.userId = u.id " +
            "WHERE e.supplierId = :supplierId " +
            "AND (:searchParam IS NULL OR LOWER(u.name) LIKE LOWER(CONCAT('%', :searchParam, '%')) " +
            "OR LOWER(u.phone) LIKE LOWER(CONCAT('%', :searchParam, '%'))) " +
            "AND (:isActive IS NULL OR e.isActive = :isActive)")
    Page<EmployeeDTO> searchEmployees(Long supplierId, String searchParam, Boolean isActive, Pageable pageable);
}
