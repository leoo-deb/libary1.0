package core;

import java.io.Serializable;

public class Book implements Serializable {
    private final String name;
    private final String synopsis;
    private final String author;
    private final Functionary functionary;

    private final int ID_BOOK;
    private static int numberID = 1;

    public Book(String name, String synopsis, String author, Functionary functionary) {
        this.name = name;
        this.synopsis = synopsis;
        this.author = author;
        this.functionary = functionary;
        this.ID_BOOK = numberID++;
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

    public int getID_BOOK() {
        return ID_BOOK;
    }

    @Override
    public String toString() {
        return String.format("""
                Book Information's:
                Name: %s
                Synopsis: %s
                Author: %s
                Code: %d
                Functionary insert: $s""", name, synopsis, author, ID_BOOK, functionary.getName());
    }
}
