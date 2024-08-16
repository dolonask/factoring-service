package kg.dev.repository;

import kg.dev.entities.FactoringApplicationGood;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FactoringApplicationGoodsRepository extends JpaRepository<FactoringApplicationGood, Long> {
    List<FactoringApplicationGood> findAllByFactoringApplicationIdIn(List<Long> factoringApplicationIds);
}
