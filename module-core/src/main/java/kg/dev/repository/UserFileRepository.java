package kg.dev.repository;

import kg.dev.entities.DataFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserFileRepository extends JpaRepository<DataFile, Long> {
}
