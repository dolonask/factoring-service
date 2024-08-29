package kg.dev.service;

import kg.dev.entities.Region;
import kg.dev.mapper.RegionMapper;
import kg.dev.model.RegionDTO;
import kg.dev.repository.RegionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RegionService {

    private final RegionRepository regionRepository;


    public ResponseEntity<List<RegionDTO>> findAll() {
        List<Region> all = regionRepository.findAll();

        List<RegionDTO> collect = all.stream().map(RegionMapper::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(collect);
    }
}
