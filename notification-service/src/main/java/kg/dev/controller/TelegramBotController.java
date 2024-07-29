package kg.dev.controller;

import kg.dev.client.TelegramBotClient;
import kg.dev.model.Message;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/telegram")
public class TelegramBotController {

    private final TelegramBotClient telegramBotClient;

    public TelegramBotController(TelegramBotClient telegramBotClient) {
        this.telegramBotClient = telegramBotClient;
    }

    @PostMapping("/send-message")
    public ResponseEntity<String> sendMessage(@RequestBody Message request) {
        String username = request.getUsername();
        String message = request.getMessage();

        long chatId = findChatIdByUsername(username);

        telegramBotClient.sendOtp(chatId, message);
        return ResponseEntity.ok("Message sent successfully to " + username);
    }

    private long findChatIdByUsername(String username) {
        return 123456789L;
    }
}
