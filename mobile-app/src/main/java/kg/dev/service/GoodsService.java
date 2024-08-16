package kg.dev.service;

import kg.dev.entities.FactoringApplicationGood;
import kg.dev.repository.FactoringApplicationGoodsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GoodsService {

    private final FactoringApplicationGoodsRepository factoringApplicationGoodsRepository;


    public FactoringApplicationGood save(FactoringApplicationGood factoringApplicationGood){
        return factoringApplicationGoodsRepository.save(factoringApplicationGood);
    }

    public List<FactoringApplicationGood> saveAll(List<FactoringApplicationGood> goods) {
        return factoringApplicationGoodsRepository.saveAll(goods);
    }

    public List<FactoringApplicationGood> fetchAllByIds(List<Long> factoringApplicationIds) {
        return factoringApplicationGoodsRepository.findAllByFactoringApplicationIdIn(factoringApplicationIds);
    }
}
