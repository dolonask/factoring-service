package kg.dev.controller;

import kg.dev.model.Message;
import kg.dev.service.TelegramBotService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/telegram")
@RequiredArgsConstructor
public class TelegramBotController {

    private final TelegramBotService telegramBotService;

    @PostMapping("/send-message")
    public ResponseEntity<String> sendMessage(@RequestBody Message request) {
        return telegramBotService.sendMessage(request);
    }
}
