package utils;

import core.Book;
import core.Functionary;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public class LogSystemUtil implements Serializable {
    private final Map<Integer, String> log = new LinkedHashMap<>();

    public void logInsert(Functionary funcLog, Book bookLog) {
        String logNow = LocalDateTime.now().format(DateTimeFormatter.ofPattern("(HH:mm:ss | yyyy-MM-dd)"));
        log.put(Integer.parseInt(bookLog.code()), "CREATE " + logNow + " - " + funcLog.getName());
    }

    public void logSetter(String oldCode, Functionary funcLog, Book bookLog) {
        String logNow = LocalDateTime.now().format(DateTimeFormatter.ofPattern("(HH:mm:ss | yyyy-MM-dd)"));
        log.put(Integer.parseInt(bookLog.code()), String.format("EDITED - OLD ID: %s - %s - %s", oldCode, logNow, funcLog.getName()));
    }

    public void logRemove(Functionary funcLog, Book bookLog) {
        String logNow = LocalDateTime.now().format(DateTimeFormatter.ofPattern("(HH:mm:ss | yyyy-MM-dd)"));
        log.put(-Integer.parseInt(bookLog.code()), String.format("REMOVED - %s - %s", logNow, funcLog.getName()));
    }

    // Lista de logs
    public void listLogs() {
        if (!log.isEmpty()) {
            var entry = log.entrySet();
            System.out.println("Log's System:");
            for (var entries : entry) {
                System.out.printf("[ID: %d] - %s\n", entries.getKey(), entries.getValue());
            }
        } else {
            throw new NoSuchElementException("No logs registered.");
        }
    }
}
