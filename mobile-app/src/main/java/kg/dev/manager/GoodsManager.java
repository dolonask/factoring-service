package kg.dev.manager;

import kg.dev.entities.FactoringApplicationGood;
import kg.dev.service.GoodsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GoodsManager {
    private GoodsService goodsService;

}
