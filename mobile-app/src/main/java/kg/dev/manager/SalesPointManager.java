package kg.dev.manager;

import kg.dev.commonmodel.PageResponse;
import kg.dev.entities.SalesPoint;
import kg.dev.mapper.SalesPointMapper;
import kg.dev.model.SalesPointDTO;
import kg.dev.service.SalesPointService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class SalesPointManager {

    private final SalesPointService salesPointService;

    public PageResponse<SalesPointDTO> search(String searchParam, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<SalesPoint> salesPointPage = salesPointService.search(searchParam, pageable);

        List<SalesPointDTO> salesPointDTOS = salesPointPage.getContent().stream().map(SalesPointMapper::toDTO).collect(Collectors.toList());
        Page<SalesPointDTO> dtoPage = new PageImpl(salesPointDTOS, pageable, salesPointPage.getTotalElements());

        return PageResponse.<SalesPointDTO>builder()
                .totalElements(dtoPage.getTotalElements())
                .totalPages(dtoPage.getTotalPages())
                .currentPage(dtoPage.getNumber())
                .size(dtoPage.getSize())
                .content(dtoPage.getContent())
                .build();
    }
}
