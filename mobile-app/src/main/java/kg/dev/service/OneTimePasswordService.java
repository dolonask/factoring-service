package kg.dev.service;

import kg.dev.JWTUtil;
import kg.dev.entities.OneTimePassword;
import kg.dev.entities.User;
import kg.dev.model.AuthenticationResponse;
import kg.dev.model.OneTimePasswordDTO;
import kg.dev.repository.OneTimePasswordRepository;
import kg.dev.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
@Slf4j
public class OneTimePasswordService {

    private final OneTimePasswordRepository oneTimePasswordRepository;
    private final UserRepository userRepository;
    private final JWTUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final UserDetailsService userDetailsService;
    private final RestTemplate restTemplate;

    Duration expirationDuration = Duration.ofMinutes(2).plusSeconds(20);

    @Autowired
    public OneTimePasswordService(OneTimePasswordRepository oneTimePasswordRepository, UserRepository userRepository, JWTUtil jwtUtil, PasswordEncoder passwordEncoder, UserDetailsService userDetailsService, RestTemplate restTemplate) {
        this.oneTimePasswordRepository = oneTimePasswordRepository;
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
        this.userDetailsService = userDetailsService;
        this.restTemplate = restTemplate;
    }

    public OneTimePasswordDTO generateOtp(OneTimePasswordDTO oneTimePasswordDTO) {
        String username = oneTimePasswordDTO.getUsername();
        OneTimePassword.OtpType otpType = oneTimePasswordDTO.getOtpType();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        String rawOtp = generateRandomOtp();
        OneTimePassword otp = new OneTimePassword();
        otp.setOtp(passwordEncoder.encode(rawOtp));
        otp.setUsername(username);
        otp.setCreationDate(LocalDateTime.now());
        otp.setAttemptCount(0);
        otp.setStatus(OneTimePassword.OtpStatus.ACTIVE);
        otp.setUpdateTime(LocalDateTime.now());
        otp.setOtpType(otpType);
        otp.setUser(user);

        oneTimePasswordRepository.save(otp);

        sendOtpNotification(username, rawOtp);

        return mapToDTO(otp);
    }

    public AuthenticationResponse validateOtp(OneTimePasswordDTO oneTimePasswordDTO) {
        String username = oneTimePasswordDTO.getUsername();
        String otp = oneTimePasswordDTO.getOtp();
        OneTimePassword oneTimePassword = oneTimePasswordRepository.findByUsernameAndStatus(username, OneTimePassword.OtpStatus.ACTIVE)
                .orElseThrow(() -> new IllegalArgumentException("Invalid OTP or username"));

        Instant now = Instant.now();
        if (oneTimePassword.getCreationDate().plus(expirationDuration).isBefore(ChronoLocalDateTime.from(now))) {
            oneTimePassword.setStatus(OneTimePassword.OtpStatus.EXPIRED);
            oneTimePasswordRepository.save(oneTimePassword);
            throw new IllegalArgumentException("OTP has expired");
        }

        if (oneTimePassword.getAttemptCount() >= 3) {
            oneTimePassword.setStatus(OneTimePassword.OtpStatus.EXPIRED);
            oneTimePasswordRepository.save(oneTimePassword);
            throw new IllegalArgumentException("OTP expired due to too many attempts");
        }

        if (!passwordEncoder.matches(otp, oneTimePassword.getOtp())) {
            throw new IllegalArgumentException("Invalid OTP");
        }

        oneTimePassword.setAttemptCount(oneTimePassword.getAttemptCount() + 1);
        oneTimePassword.setStatus(OneTimePassword.OtpStatus.USED);
        oneTimePasswordRepository.save(oneTimePassword);

        UserDetails userDetails = userDetailsService.loadUserByUsername(username);

        String accessToken = jwtUtil.generateAccessToken(userDetails);
        String refreshToken = jwtUtil.generateRefreshToken(userDetails);

        return new AuthenticationResponse(accessToken, refreshToken);
    }

    private String generateRandomOtp() {
        return String.format("%06d", new Random().nextInt(999999));
    }

    private OneTimePasswordDTO mapToDTO(OneTimePassword otp) {
        return new OneTimePasswordDTO(otp.getOtp(), otp.getUsername(), otp.getCreationDate(), otp.getAttemptCount(), otp.getStatus(), otp.getUpdateTime(), otp.getOtpType());
    }

    private void sendOtpNotification(String username, String otp) {
        String url = "http://localhost:8090/notification/api/v1/telegram/send-message";

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-API-KEY", "example-api-key-1");
        headers.set("Content-Type", "application/json");

        // Construct the message request
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("username", username);
        requestBody.put("message", otp);

        HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity, String.class);

        // Check response or log it
        if (response.getStatusCode().is2xxSuccessful()) {
            log.info("OTP sent successfully to {}", username);
        } else {
            log.warn("Failed to send OTP to {}: {}", username, response.getStatusCode());
        }
    }
}
