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
    private LocalDateTime creationDate;
    private Integer attemptCount;
    private OneTimePassword.OtpStatus status;
    private LocalDateTime updateTime;
    private OneTimePassword.OtpType otpType;
}