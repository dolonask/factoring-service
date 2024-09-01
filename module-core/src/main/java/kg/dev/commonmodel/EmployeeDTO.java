package kg.dev.commonmodel;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EmployeeDTO {
    private Long id;
    private Long userId;
    private String name;
    private String username;
    private String email;
    private Long organizationId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private boolean isActive;

    public EmployeeDTO(Long id, Long userId, String name, String username, String email,
                       Long organizationId, LocalDateTime createdAt, LocalDateTime updatedAt,
                       LocalDateTime deletedAt, Boolean isActive) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.username = username;
        this.email = email;
        this.organizationId = organizationId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.deletedAt = deletedAt;
        this.isActive = isActive;
    }

    public EmployeeDTO() {
    }
}
