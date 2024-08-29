package kg.dev.entities;

import jakarta.persistence.*;
import kg.dev.entities.enums.FileType;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "files",
        indexes = @Index(name = "idx_owner_id", columnList = "ownerId"))
@Data
public class DataFile {
    @Id
    @Column(nullable = false, unique = true)
    private String fileId;

    private Long ownerId;

    private String fileName;

    private FileType fileType;

    private String contentType;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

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
