package kg.dev.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GoodsDTO {
    private Long id;
    private String name;
    private int position;
    private double quantity;
    private double price;
    private double amount;
}
