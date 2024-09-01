package kg.dev.repository;

import kg.dev.entities.FactoringApplication;
import kg.dev.entities.enums.FactoringApplicationStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface FactoringApplicationRepository extends JpaRepository<FactoringApplication, Long> {
    @Query("SELECT fa FROM FactoringApplication fa WHERE " +
            "(fa.createdBy.id = :currentUserId) AND " +
            "(fa.createdAt BETWEEN :startDate AND :endDate) AND " +
            "(fa.actualStatus IN :statuses)")
    Page<FactoringApplication> findAllByCriteria(
            @Param("currentUserId") Long currentUserId,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate,
            @Param("statuses") List<FactoringApplicationStatus> statuses,
            Pageable pageable
    );

    @Query("SELECT fa FROM FactoringApplication fa " +
            "JOIN fa.salesPoint sp " +
            "WHERE sp.owner.id = :ownerId " +
            "AND fa.createdAt BETWEEN :startDate AND :endDate " +
            "AND fa.actualStatus IN :statuses")
    Page<FactoringApplication> findAllByOwnerId(
            @Param("ownerId") Long ownerId,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate,
            @Param("statuses") List<FactoringApplicationStatus> statuses,
            Pageable pageable
    );
}
