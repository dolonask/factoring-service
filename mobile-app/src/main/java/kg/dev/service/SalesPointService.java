package kg.dev.service;

import kg.dev.entities.SalesPoint;
import kg.dev.repository.SalesPointRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SalesPointService {
    private final SalesPointRepository salesPointRepository;


    public Page<SalesPoint> search(String searchParam, Pageable pageable) {
        return salesPointRepository.search(searchParam.toLowerCase(), pageable);
    }

    public Page<SalesPoint> fetchAllByClient(Long clientId, Pageable page) {
        return salesPointRepository.findAllByOwnerId(clientId, page);
    }
}
