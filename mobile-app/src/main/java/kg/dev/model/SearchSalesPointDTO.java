package kg.dev.model;

import lombok.Data;

@Data
public class SearchSalesPointDTO {
    private Long id;
    private String name;
    private OwnerDTO owner;
}
