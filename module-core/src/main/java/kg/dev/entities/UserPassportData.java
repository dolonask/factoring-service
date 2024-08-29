package kg.dev.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "user_passport_data")
public class UserPassportData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String passportNumber;
    private boolean isMarried;

    private LocalDateTime issuedDate;
    private LocalDateTime expiredDate;

    @OneToOne
    private DataFile passportFrontFile;

    @OneToOne
    private DataFile passportBackFile;

    @OneToOne
    private DataFile entrepreneurFile;

    @OneToOne
    private DataFile passportFrontPartnerFile;

    @OneToOne
    private DataFile passportBackPartnerFile;

    @OneToOne
    private DataFile marriageCertificateFile;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    private Long userId;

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
