package kg.dev.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "one_time_passwords")
@Data
public class OneTimePassword {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String otp;

    @Column(nullable = false)
    private String username;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private LocalDateTime creationDate;

    @Column(nullable = false)
    private Integer attemptCount;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private OtpStatus status;

    @Column(nullable = false)
    private LocalDateTime updateTime;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private OtpType otpType;

    @ManyToOne
    @JoinColumn(name = "factoring_application_id")
    private FactoringApplication factoringApplication;

    public enum OtpStatus {
        ACTIVE, USED, EXPIRED, REACHED_MAX_ATTEMPTS, CANCELLED
    }

    public enum OtpType {
        CONFIRMATION, AUTHENTICATION
    }
}
