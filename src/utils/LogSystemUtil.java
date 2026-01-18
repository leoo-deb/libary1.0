package utils;

import core.Account;
import core.Book;
import core.Functionary;
import core.Libary;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

public class LogSystemUtil  implements Serializable {
    private final Map<Integer, String> log = new LinkedHashMap<>();


    private final Account account;
    private final Libary libary;

    public LogSystemUtil(Account account, Libary libary) {
        this.account = account;
        this.libary = libary;
    }

    public void logInsert(Functionary functionaryLog, Book bookLog) {
        String logNow = LocalDateTime.now().format(DateTimeFormatter.ofPattern("(HH:mm:ss | dd/MM/yyyy)"));
        log.put(bookLog.getID_BOOK(), "CREATE " + logNow + " - " + functionaryLog.getName());
    }
}
