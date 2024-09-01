package kg.dev.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;

import java.time.LocalDateTime;

/**
 * Поставщик
 * */
@Entity
@Table(name = "suppliers")
@Data
@NoArgsConstructor
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String phone;

    private String address;

    private String location;


    @Column(nullable = false)
    private LocalDateTime dateOfRegistration;

    private String bankRequisite;

    private String bik;

    @ManyToOne
    private DataFile agreementFile;

    private LocalDateTime agreementStartDate;
    private LocalDateTime agreementEndDate;

    @ManyToOne
    private Region region;

    @ManyToOne
    private Bank bank;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    @CreatedBy
    private User createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by")
    @LastModifiedBy
    private User updatedBy;

    public Supplier(Long id) {
        this.id = id;
    }
}
