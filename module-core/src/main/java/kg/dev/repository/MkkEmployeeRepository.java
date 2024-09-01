package kg.dev.repository;

import kg.dev.commonmodel.EmployeeDTO;
import kg.dev.entities.MkkEmployee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MkkEmployeeRepository extends JpaRepository<MkkEmployee, Long> {

    List<MkkEmployee> findAllByUserIdInAndDeletedAtIsNullAndIsActiveTrue(List<Long> userIds);

    Optional<MkkEmployee> findByUserIdAndDeletedAtIsNullAndIsActive(Long userId, boolean active);

    @Query("SELECT new kg.dev.commonmodel.EmployeeDTO(e.id, u.id, u.name, u.username, u.email, e.mkkId, e.createdAt, e.updatedAt, e.deletedAt, e.isActive) " +
            "FROM MkkEmployee e " +
            "JOIN User u ON e.userId = u.id " +
            "WHERE e.mkkId = :mkkId " +
            "AND (:searchParam IS NULL OR LOWER(u.name) LIKE LOWER(CONCAT('%', :searchParam, '%')) " +
            "OR LOWER(u.phone) LIKE LOWER(CONCAT('%', :searchParam, '%'))) " +
            "AND (:isActive IS NULL OR e.isActive = :isActive)")
    Page<EmployeeDTO> searchEmployees(@Param("mkkId") Long mkkId,
                                      @Param("searchParam") String searchParam,
                                      @Param("isActive") Boolean isActive,
                                      Pageable pageable);
}
