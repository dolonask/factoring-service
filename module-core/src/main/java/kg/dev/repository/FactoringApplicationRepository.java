package kg.dev.repository;

import kg.dev.entities.FactoringApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FactoringApplicationRepository extends JpaRepository<FactoringApplication, Long> {
}
