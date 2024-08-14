package kg.dev.service;

import kg.dev.entities.SalesPoint;
import kg.dev.entities.User;
import kg.dev.model.SalesPointDTO;
import kg.dev.repository.SalesPointRepository;
import kg.dev.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class SalesPointService {

    private final SalesPointRepository salesPointRepository;
    private final UserRepository userRepository;

    @Autowired
    public SalesPointService(SalesPointRepository salesPointRepository, UserRepository userRepository) {
        this.salesPointRepository = salesPointRepository;
        this.userRepository = userRepository;
    }

    public SalesPointDTO createSalesPoint(SalesPointDTO salesPointDTO) {
        User user = userRepository.findById(salesPointDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        SalesPoint salesPoint = new SalesPoint();
        updateSalesPointFromDTO(salesPointDTO, salesPoint, user);
        salesPointRepository.save(salesPoint);
        return mapToDTO(salesPoint);
    }

    public SalesPointDTO updateSalesPoint(Long id, SalesPointDTO salesPointDTO) {
        SalesPoint salesPoint = salesPointRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SalesPoint not found"));
        User user = userRepository.findById(salesPointDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        updateSalesPointFromDTO(salesPointDTO, salesPoint, user);
        salesPointRepository.save(salesPoint);
        return mapToDTO(salesPoint);
    }

    public void deleteSalesPoint(Long id) {
        salesPointRepository.deleteById(id);
    }

    public SalesPointDTO getSalesPointById(Long id) {
        SalesPoint salesPoint = salesPointRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SalesPoint not found"));
        return mapToDTO(salesPoint);
    }

    public Page<SalesPointDTO> searchSalesPoints(String name, Pageable pageable) {
        Page<SalesPoint> page = salesPointRepository.findByNameContainingIgnoreCase(name, pageable);
        return page.map(this::mapToDTO);
    }

    private void updateSalesPointFromDTO(SalesPointDTO dto, SalesPoint entity, User user) {
        entity.setName(dto.getName());
        entity.setCity(dto.getCity());
        entity.setLocation(dto.getLocation());
        entity.setStreet(dto.getStreet());
        entity.setHouseNumber(dto.getHouseNumber());
        entity.setLatLon(dto.getLatLon());
        entity.setOwner(user);
    }

    private SalesPointDTO mapToDTO(SalesPoint salesPoint) {
        return new SalesPointDTO(
                salesPoint.getId(),
                salesPoint.getName(),
                salesPoint.getCity(),
                salesPoint.getLocation(),
                salesPoint.getStreet(),
                salesPoint.getHouseNumber(),
                salesPoint.getLatLon(),
                salesPoint.getOwner().getId()
        );
    }
}
