package ru.university.textbot;

import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;
import ru.university.textbot.config.BotConfig;
import ru.university.textbot.utils.Logger;

public class TextBotApplication {
    public static void main(String[] args) {
        Logger.logInfo("Starting application...");

        try {
            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            TextProcessorBot bot = new TextProcessorBot();
            botsApi.registerBot(bot);

            System.out.println("Bot successfully started!");
            System.out.println("Bot name: @" + BotConfig.BOT_USERNAME);
            System.out.println("Waiting for messages...");
            System.out.println("Press Ctrl+C to stop");
            System.out.println("Logs are written to src/main/resources/bot.log");

            Logger.logInfo("Bot registered and ready");

        } catch (TelegramApiException e) {
            Logger.logError("Critical error starting bot", e);
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}