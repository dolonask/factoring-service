package kg.dev.manager;

import kg.dev.commonmodel.PageResponse;
import kg.dev.entities.SalesPoint;
import kg.dev.mapper.SalesPointMapper;
import kg.dev.model.SalesPointDTO;
import kg.dev.service.SalesPointService;
import kg.dev.utils.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class SalesPointManager {

    private final SalesPointService salesPointService;

    public ResponseEntity<PageResponse<SalesPointDTO>> search(String searchParam, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<SalesPoint> salesPointPage = salesPointService.search(searchParam, pageable);
        return buildPageResponse(salesPointPage, pageable);
    }

    public ResponseEntity<PageResponse<SalesPointDTO>> fetchClientSalesPoints(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Long currentUserId = AuthUtil.getCurrentUserId();
        Page<SalesPoint> salesPointPage = salesPointService.fetchAllByClient(currentUserId, pageable);
        return buildPageResponse(salesPointPage, pageable);
    }

    private ResponseEntity<PageResponse<SalesPointDTO>> buildPageResponse(Page<SalesPoint> salesPointPage, Pageable pageable) {
        List<SalesPointDTO> salesPointDTOS = salesPointPage.getContent().stream()
                .map(SalesPointMapper::toDTO)
                .collect(Collectors.toList());
        Page<SalesPointDTO> dtoPage = new PageImpl<>(salesPointDTOS, pageable, salesPointPage.getTotalElements());

        PageResponse<SalesPointDTO> pageResponse = PageResponse.<SalesPointDTO>builder()
                .totalElements(dtoPage.getTotalElements())
                .totalPages(dtoPage.getTotalPages())
                .currentPage(dtoPage.getNumber())
                .size(dtoPage.getSize())
                .content(dtoPage.getContent())
                .build();

        return ResponseEntity.ok(pageResponse);
    }

}
