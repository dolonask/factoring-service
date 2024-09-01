package kg.dev.client;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityNotFoundException;
import kg.dev.config.BotProperties;
import kg.dev.service.TelegramBotService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Contact;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.BotSession;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
@Configuration
public class TelegramBotClient extends TelegramLongPollingBot {


    public final BotProperties botProperties;
    private BotSession botSession;

    @Autowired
    @Lazy
    private TelegramBotService telegramBotService;


    @Override
    public String getBotUsername() {
        return botProperties.getName();
    }

    @Override
    public String getBotToken() {
        return botProperties.getToken();
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String messageText = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();
            String username = update.getMessage().getFrom().getUserName();

            // Process the message and ask for phone number if needed
            if (messageText.equalsIgnoreCase("/start")) {
                sendWelcomeMessage(chatId);
            } else if (messageText.equalsIgnoreCase("/sendphone")) {
                requestPhoneNumber(chatId);
            }
        } else if (update.hasMessage() && update.getMessage().hasContact()) {
            long chatId = update.getMessage().getChatId();
            Contact contact = update.getMessage().getContact();
            String phoneNumber = contact.getPhoneNumber();
            String username = update.getMessage().getFrom().getUserName();
            log.info("phoneNumber: {}", phoneNumber);
            log.info("username: {}", username);
            log.info("chatId:{}", chatId);
            SendMessage message = new SendMessage();
            message.setChatId(chatId);
            String cleanedPhoneNumber = phoneNumber.replaceAll("\\D", "");
            try {
                telegramBotService.updateChatId(cleanedPhoneNumber, chatId);
                message.setText("Данные обновлены");
            } catch (EntityNotFoundException e) {
                log.warn("Unable to update chat ID: {}", e.getMessage());
                message.setText("Зарегистрируйтесь в системе, по вашему номеру телефона отсуствуют данные в системе");
            }

            try {
                execute(message);
            } catch (TelegramApiException ex) {
                log.error("TelegramApiException: {}", ex.getMessage());
            }
        }
    }

    public void sendMessage(long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId);
        message.setText(text);
        try {
            execute(message);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
    private void sendWelcomeMessage(long chatId) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId);
        message.setText("Welcome! To proceed, please share your phone number using the /sendphone command.");
        try {
            execute(message);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    private void requestPhoneNumber(long chatId) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId);
        message.setText("Please share your phone number by clicking the button below.");

        // Create a button that allows the user to share their contact
        ReplyKeyboardMarkup keyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> keyboard = new ArrayList<>();
        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton("Share Phone Number");
        button.setRequestContact(true); // This will prompt the user to share their contact
        row.add(button);
        keyboard.add(row);
        keyboardMarkup.setKeyboard(keyboard);
        message.setReplyMarkup(keyboardMarkup);

        try {
            execute(message);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    @PostConstruct
    public void init() {
        try {
            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            botSession = botsApi.registerBot(this);
            log.info("Telegram bot registered successfully");
        } catch (TelegramApiException e) {
            log.error("Error registering the bot", e);
        }
    }
}
