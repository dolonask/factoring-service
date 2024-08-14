package kg.dev.service;

import io.micrometer.core.instrument.binder.logging.LogbackMetrics;
import jakarta.persistence.EntityNotFoundException;
import kg.dev.client.TelegramBotClient;
import kg.dev.entities.User;
import kg.dev.exception.DataEmptyException;
import kg.dev.exception.UserNotFoundException;
import kg.dev.model.Message;
import kg.dev.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class TelegramBotService {

    private final UserRepository userRepository;
    private final TelegramBotClient telegramBotClient;

    public void updateChatId(String phone, Long chatId){
        Optional<User> userOptional = userRepository.findByPhone(phone);
        if (userOptional.isPresent()){
            User user = userOptional.get();
            user.setChatId(chatId);
            userRepository.save(user);
            return;
        }
        log.warn("User by phone:{} not found", phone);
        throw new EntityNotFoundException("User not found");
    }

    public ResponseEntity<String> sendMessage(Message request) {
        Optional<User> optionalUser = userRepository.findByPhone(request.getUsername());
        if (optionalUser.isPresent()){
            User user = optionalUser.get();
            if (user.getChatId() == null){
                throw new DataEmptyException("User chat id is null");
            }
            telegramBotClient.sendMessage(user.getChatId(), request.getMessage());
            return ResponseEntity.ok("Message sent successfully");
        }

        throw new UserNotFoundException("User not found");
    }
}
