package kg.dev.entities;

import jakarta.persistence.*;
import kg.dev.entities.enums.FactoringApplicationStatus;
import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "factoring_applications")
@Data
@EntityListeners(AuditingEntityListener.class)
public class FactoringApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = true)
    private String factoringNumber;

    @ManyToOne
    @JoinColumn(name = "id_mkks")
    private Mkk mkk;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @Column(name = "duration")
    private Integer duration;

    @Column(name = "description")
    private String description;

    @ManyToOne
    @JoinColumn(name = "id_supplier")
    private Supplier supplier;

    @Column(name = "actual_status")
    @Enumerated(EnumType.STRING)
    private FactoringApplicationStatus actualStatus;

    @Column(name = "last_status")
    @Enumerated(EnumType.STRING)
    private FactoringApplicationStatus previousStatus;

    @ManyToOne
    @JoinColumn(name = "created_by")
    @CreatedBy
    private User createdBy;


    @Column(name = "amount")
    private Double amount;

    @ManyToOne
    @JoinColumn(name = "id_sales_point")
    private SalesPoint salesPoint;


    @Transient
    private List<FactoringApplicationGood> goods;

    @Column(name = "credit_period")
    private Integer creditPeriod;

    @Column(name = "credit_amount")
    private Double creditAmount;

    @Column(name = "overpay_amount")
    private Double overpayAmount;

    @Column(name = "start_date_credit")
    private LocalDateTime startDateCredit;

    @Column(name = "end_date_credit")
    private LocalDateTime endDateCredit;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
