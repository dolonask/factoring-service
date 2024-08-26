package kg.dev.entities;

import jakarta.persistence.*;
import kg.dev.entities.enums.FileType;
import lombok.Data;

@Entity
@Table(name = "user_files")
@Data
public class UserFile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    @Column(nullable = false, unique = true)
    private String fileId;

    private String fileName;

    private FileType fileType;

    @Column
    private String contentType;
}
