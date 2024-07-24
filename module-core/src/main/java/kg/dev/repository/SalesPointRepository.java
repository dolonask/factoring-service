package kg.dev.repository;

import kg.dev.entities.SalesPoint;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalesPointRepository extends JpaRepository<SalesPoint, Long> {
    Page<SalesPoint> findByNameContainingIgnoreCase(String name, Pageable pageable);
}

