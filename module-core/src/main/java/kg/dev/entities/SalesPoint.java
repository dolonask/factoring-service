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
    @TableGenerator(
            name = "salesPointGen",
            table = "ID_GEN",
            pkColumnName = "GEN_KEY",
            valueColumnName = "GEN_VALUE",
            pkColumnValue = "SALES_POINT_ID",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "salesPointGen")
    private Long id;

    @Column(nullable = false)
    private String name;

    private String city;
    private String location;
    private String street;
    private String houseNumber;
    private String latLon;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
