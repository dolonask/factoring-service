package kg.dev.commonmodel;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PageResponse <T>{
    private long totalElements;
    private int totalPages;
    private int currentPage;
    private int size;
    private List<T> content;
}
