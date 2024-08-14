package kg.dev.entities;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import kg.dev.entities.enums.FactoringApplicationStatus;
import lombok.Data;

@Entity
@Table(name = "factoring_application_histories")
@Data
public class FactoringApplicationHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long factoringApplicationId;

    private Long createdBy;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private FactoringApplicationStatus changedFrom;

    @Enumerated(EnumType.STRING)
    private FactoringApplicationStatus changedTo;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
