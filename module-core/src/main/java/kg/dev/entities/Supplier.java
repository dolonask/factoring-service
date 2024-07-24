package kg.dev.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Поставщик
 * */
@Entity
@Table(name = "suppliers")
@Data
public class Supplier {
    @Id
    @TableGenerator(
            name = "supplierGen",
            table = "ID_GEN",
            pkColumnName = "GEN_KEY",
            valueColumnName = "GEN_VALUE",
            pkColumnValue = "SUPPLIER_ID",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "supplierGen")
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String phone;

    private String address;

    @Column(nullable = false)
    private LocalDateTime dateOfRegistration;

    private String bankRequisite;
}
