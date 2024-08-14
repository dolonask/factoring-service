package kg.dev.entities;

import jakarta.persistence.*;
import lombok.Data;


/**
 * Торговая точка
 * */
@Entity
@Table(name = "sales_points")
@Data
public class SalesPoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String city;
    private String location;
    private String street;
    private String houseNumber;
    private String latLon;
    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;
}
