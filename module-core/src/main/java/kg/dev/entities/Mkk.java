package kg.dev.entities;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;

import java.time.LocalDateTime;


@Entity
@Table(name = "mkks")
@Data
public class Mkk {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String address;
    private String location;

    private LocalDateTime dateOfRegistration;

    private String certificateNumber;

    private String founderName;
    private String phoneNumbers;

    private LocalDateTime deletedDate;

    @ManyToOne
    private Region region;

    @ManyToOne
    private DataFile agreementFile;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    @CreatedBy
    private User createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by")
    @LastModifiedBy
    private User updatedBy;
}
