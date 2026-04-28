package ru.university.textbot.utils;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    private static final String LOG_FILE = "src/main/resources/bot.log";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void logInfo(String message) {
        log("INFO", message, null);
    }

    public static void logError(String message, Exception e) {
        log("ERROR", message, e);
    }

    private static void log(String level, String message, Exception e) {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        String logMessage = String.format("[%s] [%s] %s", timestamp, level, message);

        System.err.println(logMessage);

        try (PrintWriter out = new PrintWriter(new FileWriter(LOG_FILE, true))) {
            out.println(logMessage);
            if (e != null) {
                e.printStackTrace(out);
            }
        } catch (Exception ex) {
            System.err.println("Не удалось записать лог: " + ex.getMessage());
        }
    }
}