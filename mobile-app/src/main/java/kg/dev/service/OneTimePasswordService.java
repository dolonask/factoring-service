package kg.dev.service;

import kg.dev.JWTUtil;
import kg.dev.entities.FactoringApplication;
import kg.dev.entities.OneTimePassword;
import kg.dev.entities.User;
import kg.dev.exception.OtpException;
import kg.dev.exception.ValidationException;
import kg.dev.model.AuthenticationResponse;
import kg.dev.model.OneTimePasswordDTO;
import kg.dev.model.OtpStateCode;
import kg.dev.repository.OneTimePasswordRepository;
import kg.dev.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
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
import java.util.Optional;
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

    private final Integer MAX_ATTEMPT_COUNT = 3;

    @Value("${telegram.x-api-key}")
    private String telegramApiKey;

    @Value("${notification.service.url}")
    private String notificationServiceUrl;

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
        User user = userRepository.findByPhone(username)
                .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден"));

        if (user.getChatId() == null){
            throw new ValidationException(HttpStatus.CONFLICT.value(), "У пользователя нет данных телеграм аккаунта");
        }

        Optional<OneTimePassword> currentOptional = oneTimePasswordRepository.findByUserIdAndStatus(user.getId(), OneTimePassword.OtpStatus.ACTIVE);

        if (currentOptional.isPresent()) {
            OneTimePassword currentOTP = currentOptional.get();
            currentOTP.setStatus(OneTimePassword.OtpStatus.CANCELLED);
            oneTimePasswordRepository.save(currentOTP);
        }
        String rawOtp = generateRandomOtp();
        OneTimePassword otp = new OneTimePassword();
        otp.setOtp(passwordEncoder.encode(rawOtp));
        otp.setUsername(user.getPhone());
        otp.setCreationDate(LocalDateTime.now());
        otp.setAttemptCount(0);
        otp.setStatus(OneTimePassword.OtpStatus.ACTIVE);
        otp.setUpdateTime(LocalDateTime.now());
        otp.setOtpType(OneTimePassword.OtpType.AUTHENTICATION);
        otp.setUser(user);

        oneTimePasswordRepository.save(otp);

        sendOtpNotification(user.getPhone(), "Ваш код для входа в мобильное приложение:" + rawOtp);

        return mapToDTO(otp);
    }

    public AuthenticationResponse validateOtp(OneTimePasswordDTO oneTimePasswordDTO) {
        String username = oneTimePasswordDTO.getUsername();
        String otp = oneTimePasswordDTO.getOtp();
        OneTimePassword oneTimePassword = oneTimePasswordRepository.findByUsernameAndStatus(username, OneTimePassword.OtpStatus.ACTIVE)
                .orElseThrow(() -> new OtpException(OtpStateCode.EXPIRED.getCode(), "Неверный код"));


        validateOtp(oneTimePassword, otp);

        oneTimePassword.setAttemptCount(oneTimePassword.getAttemptCount() + 1);
        oneTimePassword.setStatus(OneTimePassword.OtpStatus.USED);
        oneTimePasswordRepository.save(oneTimePassword);

        UserDetails userDetails = userDetailsService.loadUserByUsername(username);

        String accessToken = jwtUtil.generateAccessToken(userDetails);
        String refreshToken = jwtUtil.generateRefreshToken(userDetails);

        return new AuthenticationResponse(accessToken, refreshToken, oneTimePassword.getUser().getRole().getName().name());
    }

    private String generateRandomOtp() {
        return String.format("%06d", new Random().nextInt(999999));
    }

    private OneTimePasswordDTO mapToDTO(OneTimePassword otp) {
        return new OneTimePasswordDTO(null, otp.getUsername(), 0);
    }

    private void sendOtpNotification(String username, String message) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-API-KEY", telegramApiKey);
        headers.set("Content-Type", "application/json");


        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("username", username);
        requestBody.put("message", message);

        HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<String> response = restTemplate.exchange(notificationServiceUrl, HttpMethod.POST, requestEntity, String.class);

        if (response.getStatusCode().is2xxSuccessful()) {
            log.info("OTP sent successfully to {}", username);
        } else {
            log.warn("Failed to send OTP to {}: {}", username, response.getStatusCode());
        }
    }

    public Optional<OneTimePassword> fetchOtpByFactoringIdForConfirmation(Long factoringApplicationId, OneTimePassword.OtpStatus otpStatus) {
        return oneTimePasswordRepository.findByFactoringApplicationIdAndStatus(factoringApplicationId, otpStatus);
    }

    public void validateOtp(OneTimePassword oneTimePassword, String otp) {
        if (oneTimePassword.getCreationDate().plus(expirationDuration).isBefore(LocalDateTime.now())) {
            oneTimePassword.setStatus(OneTimePassword.OtpStatus.EXPIRED);
            oneTimePasswordRepository.save(oneTimePassword);
            throw new OtpException(OtpStateCode.EXPIRED.getCode(), "Истекло время действия кода");
        }

        if (oneTimePassword.getAttemptCount() >= MAX_ATTEMPT_COUNT) {
            oneTimePasswordRepository.save(oneTimePassword);
            throw new OtpException(OtpStateCode.REACHED_MAX_ATTEMPTS.getCode(), "Запросите новый код, слишком много попыток");
        }

        if (!passwordEncoder.matches(otp, oneTimePassword.getOtp())) {
            oneTimePassword.setAttemptCount((oneTimePassword.getAttemptCount() != null ? oneTimePassword.getAttemptCount() : 0) + 1);
            if (oneTimePassword.getAttemptCount() >= MAX_ATTEMPT_COUNT) {
                oneTimePassword.setStatus(OneTimePassword.OtpStatus.REACHED_MAX_ATTEMPTS);
            }
            oneTimePasswordRepository.save(oneTimePassword);
            throw new OtpException(OtpStateCode.NOT_MATCHED.getCode(), "ОТП код не совпадает");
        }
    }

    public void confirm(OneTimePassword oneTimePassword) {
        oneTimePassword.setAttemptCount((oneTimePassword.getAttemptCount() != null ? oneTimePassword.getAttemptCount() : 0) + 1);
        oneTimePassword.setStatus(OneTimePassword.OtpStatus.USED);
        oneTimePasswordRepository.save(oneTimePassword);
    }

    public void generateConfirmOtp(FactoringApplication factoringApplication, User user) {
        Optional<OneTimePassword> optionalOneTimePassword = fetchOtpByFactoringIdForConfirmation(factoringApplication.getId(), OneTimePassword.OtpStatus.ACTIVE);
        if (optionalOneTimePassword.isPresent()) {
            OneTimePassword oneTimePassword = optionalOneTimePassword.get();
            oneTimePassword.setStatus(OneTimePassword.OtpStatus.CANCELLED);
            oneTimePasswordRepository.save(oneTimePassword);
        }

        OneTimePassword otp = new OneTimePassword();
        String rawOtp = generateRandomOtp();
        otp.setOtp(passwordEncoder.encode(rawOtp));
        otp.setUsername(user.getPhone());
        otp.setCreationDate(LocalDateTime.now());
        otp.setAttemptCount(0);
        otp.setStatus(OneTimePassword.OtpStatus.ACTIVE);
        otp.setUpdateTime(LocalDateTime.now());
        otp.setOtpType(OneTimePassword.OtpType.CONFIRMATION);
        otp.setUser(user);
        otp.setFactoringApplication(factoringApplication);

        oneTimePasswordRepository.save(otp);

        sendOtpNotification(user.getPhone(), "Ваш код:+" + rawOtp + " для подтверждения заявки под номером:" + factoringApplication.getFactoringNumber() + " на сумму:" + factoringApplication.getCreditAmount());
    }
}
