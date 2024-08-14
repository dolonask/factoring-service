package kg.dev.entities;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "factoring_application_goods")
@Data
public class FactoringApplicationGood {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_factoring_applications")
    private FactoringApplication factoringApplication;

    @Column(name = "position")
    private int position;

    @Column(name = "name")
    private String name;

    @Column(name = "quantity")
    private double quantity;

    @Column(name = "price")
    private double price;

    @Column(name = "amount")
    private double amount;
}
