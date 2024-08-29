package kg.dev.entities;

import jakarta.persistence.*;
import lombok.Data;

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

    @Column(nullable = false)
    private LocalDateTime dateOfRegistration;

    private String certificateNumber;

    private String founderName;
    private String phoneNumbers;

    @ManyToOne
    private Region region;

    @ManyToOne
    private DataFile agreementFile;
}
