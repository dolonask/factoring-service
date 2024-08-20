package kg.dev.model;

import kg.dev.entities.OneTimePassword;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OneTimePasswordDTO {
    private String otp;
    private String username;
    private Integer attemptCount;
}