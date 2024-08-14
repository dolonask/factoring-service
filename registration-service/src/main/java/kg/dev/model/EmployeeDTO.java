package kg.dev.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EmployeeDTO {
    private Long id;
    private Long userId;
    private String name;
    private String username;
    private String password;
    private String email;
    private Long organizationId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private boolean isActive;
}
