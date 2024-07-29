package kg.dev.service;

import kg.dev.JWTUtil;
import kg.dev.entities.OneTimePassword;
import kg.dev.entities.User;
import kg.dev.model.AuthenticationResponse;
import kg.dev.model.OneTimePasswordDTO;
import kg.dev.repository.OneTimePasswordRepository;
import kg.dev.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class OneTimePasswordService {

    private final OneTimePasswordRepository oneTimePasswordRepository;
    private final UserRepository userRepository;
    private final JWTUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final UserDetailsService userDetailsService;

    @Autowired
    public OneTimePasswordService(OneTimePasswordRepository oneTimePasswordRepository, UserRepository userRepository, JWTUtil jwtUtil, PasswordEncoder passwordEncoder, UserDetailsService userDetailsService) {
        this.oneTimePasswordRepository = oneTimePasswordRepository;
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
        this.userDetailsService = userDetailsService;
    }

    public OneTimePasswordDTO generateOtp(OneTimePasswordDTO oneTimePasswordDTO) {
        String username = oneTimePasswordDTO.getUsername();
        OneTimePassword.OtpType otpType = oneTimePasswordDTO.getOtpType();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        OneTimePassword otp = new OneTimePassword();
        otp.setOtp(passwordEncoder.encode(generateRandomOtp()));
        otp.setUsername(username);
        otp.setCreationDate(LocalDateTime.now());
        otp.setAttemptCount(0);
        otp.setStatus(OneTimePassword.OtpStatus.ACTIVE);
        otp.setUpdateTime(LocalDateTime.now());
        otp.setOtpType(otpType);

        oneTimePasswordRepository.save(otp);
        return mapToDTO(otp);
    }

    public AuthenticationResponse validateOtp(OneTimePasswordDTO oneTimePasswordDTO) {
        String username = oneTimePasswordDTO.getUsername();
        String otp = oneTimePasswordDTO.getOtp();
        OneTimePassword oneTimePassword = oneTimePasswordRepository.findByUsernameAndStatus(username, OneTimePassword.OtpStatus.ACTIVE)
                .orElseThrow(() -> new IllegalArgumentException("Invalid OTP or username"));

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
}

