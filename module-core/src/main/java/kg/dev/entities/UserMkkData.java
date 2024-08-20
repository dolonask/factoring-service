package kg.dev.entities;

import jakarta.persistence.*;
import kg.dev.entities.enums.UserMkkDataStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_mkk_data")
@Data
public class UserMkkData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Long userId;

    private Long mkkId;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    private Double creditAmountLimit;

    private Double usedAmount;

    @Enumerated(EnumType.STRING)
    private UserMkkDataStatus actualStatus;
}
