package kg.dev.repository;


import kg.dev.entities.Mkk;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MkkRepository extends JpaRepository<Mkk, Long> {


    @Query("SELECT m FROM Mkk m " +
            "LEFT JOIN m.agreementFile af " +
            "WHERE (:searchParam IS NULL OR LOWER(m.founderName) LIKE LOWER(CONCAT('%', :searchParam, '%')) " +
            "OR LOWER(m.name) LIKE LOWER(CONCAT('%', :searchParam, '%')) " +
            "OR LOWER(af.fileName) LIKE LOWER(CONCAT('%', :searchParam, '%')))")
    Page<Mkk> searchMkks(@Param("searchParam") String searchParam, Pageable pageable);
}
