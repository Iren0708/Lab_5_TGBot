package ru.university.textbot;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import ru.university.textbot.config.BotConfig;
import ru.university.textbot.processor.TextProcessor;
import ru.university.textbot.utils.Logger;

public class TextProcessorBot extends TelegramLongPollingBot {

    @Override
    public String getBotUsername() {
        return BotConfig.BOT_USERNAME;
    }

    @Override
    public String getBotToken() {
        return BotConfig.BOT_TOKEN;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String messageText = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();
            String userName = update.getMessage().getFrom().getFirstName();

            Logger.logInfo("Сообщение от " + userName + ": " + messageText);

            String response;

            if (messageText.equals("/start")) {
                response = "👋 Привет, " + userName + "! Я удаляю гласные буквы из текста.\n\n" +
                        "📝 Отправь мне любое сообщение, и я удалю из него все гласные буквы.\n\n" +
                        "🔧 Команды:\n" +
                        "/help - показать справку\n" +
                        "/about - информация о боте";
            }
            else if (messageText.equals("/help")) {
                response = "📖 *Как я работаю:*\n" +
                        "Удаляю все гласные буквы (а, е, ё, и, о, у, ы, э, ю, я)\n\n" +
                        "*Пример:*\n" +
                        "`Программирование` → `Пргрммвн`\n" +
                        "`Привет мир` → `Првт мр`\n\n" +
                        "*Доступные команды:*\n" +
                        "/start - приветствие\n" +
                        "/help - эта справка\n" +
                        "/about - информация о боте";
            }
            else if (messageText.equals("/about")) {
                response = "🤖 *Телеграм Бот*\n" +
                        "Лабораторная работа №5\n" +
                        "Задание №5: Удалитель гласных\n" +
                        "Разработан с использованием Telegram Bot API";
            }
            else {
                String processed = TextProcessor.removeVowels(messageText);
                response = "✂️ *Без гласных:*\n`" + processed + "`";
            }

            SendMessage message = new SendMessage();
            message.setChatId(String.valueOf(chatId));
            message.setText(response);
            message.setParseMode("Markdown");

            try {
                execute(message);
                Logger.logInfo("Ответ отправлен пользователю " + userName);
            } catch (TelegramApiException e) {
                Logger.logError("Ошибка отправки сообщения пользователю " + userName, e);
            }
        }
    }
}