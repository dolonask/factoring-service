package kg.dev.repository;

import kg.dev.entities.FactoringApplicationGood;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FactoringApplicationGoodsRepository extends JpaRepository<FactoringApplicationGood, Long> {
}
