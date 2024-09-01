package kg.dev.repository;

import kg.dev.entities.SalesPoint;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SalesPointRepository extends JpaRepository<SalesPoint, Long> {
    Page<SalesPoint> findByNameContainingIgnoreCase(String name, Pageable pageable);

    @Query("SELECT sp FROM SalesPoint sp " +
            "JOIN sp.owner u " +
            "WHERE sp.isActive = true " +
            "AND (LOWER(sp.name) LIKE CONCAT('%', :searchParam, '%') " +
            "OR LOWER(u.name) LIKE CONCAT('%', :searchParam, '%') " +
            "OR u.pin LIKE CONCAT('%', :searchParam, '%') " +
            "OR u.phone LIKE CONCAT('%', :searchParam, '%'))")
    Page<SalesPoint> search(@Param("searchParam") String searchParam, Pageable pageable);

    Page<SalesPoint> findAllByOwnerId(Long ownerId, Pageable pageable);
}

