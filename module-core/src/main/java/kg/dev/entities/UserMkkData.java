package kg.dev.entities;

import jakarta.persistence.*;
import kg.dev.entities.enums.UserMkkDataStatus;
import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;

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

    private Integer maxPeriod;
    private Integer minPeriod;
    private Double percentage;
    private String contractNumber;
    private String secretWord;
    private LocalDateTime contractStartTime;
    private LocalDateTime contractEndTime;

    @ManyToOne
    private DataFile agreementFile;

    @ManyToOne
    @JoinColumn(name = "created_by")
    @CreatedBy
    private User createdBy;

    @ManyToOne
    @JoinColumn(name = "updated_by")
    @LastModifiedBy
    private User updatedBy;

    @Transient
    private Mkk mkk;

    @Transient
    private User user;
}
