package kg.dev.controller;

import kg.dev.entities.OneTimePassword;
import kg.dev.model.AuthenticationResponse;
import kg.dev.model.OneTimePasswordDTO;
import kg.dev.service.OneTimePasswordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/otp")
public class OneTimePasswordController {

    private final OneTimePasswordService oneTimePasswordService;

    @Autowired
    public OneTimePasswordController(OneTimePasswordService oneTimePasswordService) {
        this.oneTimePasswordService = oneTimePasswordService;
    }

    @PostMapping("/generate")
    public ResponseEntity<OneTimePasswordDTO> generateOtp(@RequestBody OneTimePasswordDTO oneTimePasswordDTO) {
        OneTimePasswordDTO otp = oneTimePasswordService.generateOtp(oneTimePasswordDTO);
        return ResponseEntity.ok(otp);
    }

    @PostMapping("/validate")
    public ResponseEntity<AuthenticationResponse> validateOtp(@RequestBody OneTimePasswordDTO oneTimePasswordDTO) {
        AuthenticationResponse tokens = oneTimePasswordService.validateOtp(oneTimePasswordDTO);
        return ResponseEntity.ok(tokens);
    }
}
