package core;

import java.io.Serializable;
import java.util.Random;

public class Book implements Serializable {
    private final String name;
    private final String synopsis;
    private final String author;
    private final Functionary functionary;

    private final Random randomCode = new Random();
    private final int code;

    public Book(String name, String synopsis, String author, Functionary functionary) {
        this.name = name;
        this.synopsis = synopsis;
        this.author = author;
        this.functionary = functionary;
        this.code = randomCode.nextInt(10000, 100000);
    }

    public String getName() {
        return name;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public String getAuthor() {
        return author;
    }

    public String code() {
        return String.valueOf(code);
    }

    @Override
    public String toString() {
        return String.format("""
                Book Information's:
                Name: %s
                Synopsis: %s
                Author: %s
                Code: %d
                Functionary insert: %s""", name, synopsis, author, code, functionary.getName());
    }
}
