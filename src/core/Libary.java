package core;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import static io.Output.write;

public class Libary implements Serializable {
    private final List<Book> bookList = new ArrayList<>();

    public Book addBook(String name, String synopsis, String author, Functionary functionary) {
        if (bookList.stream().anyMatch(b -> b.getName().equals(name))) {
            throw new IllegalArgumentException("This name already exist.");
        }
        validationBook(name, synopsis, author);

        Book newBook = new Book(name, synopsis, author, functionary);
        bookList.add(newBook);

        return newBook;
    }

    public Book setterBook(int code, String newName, String newSynopsis, String newAuthor, Functionary functionary) {
        validationBook(newName, newSynopsis, newAuthor);

        Book searchBook = bookList.stream()
                .filter(b -> String.valueOf(b.getID_BOOK()).equals(String.valueOf(code)))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Book not found."));

        Book setBook = new Book(newName, newSynopsis, newAuthor, functionary);
        bookList.set(bookList.indexOf(searchBook), setBook);
        return setBook;
    }

    public Book removerBook(int code, Functionary functionary) {
        Book removeBook = bookList.stream()
                .filter(b -> String.valueOf(b.getID_BOOK()).equals(String.valueOf(code)))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Book not found."));

       if (!bookList.removeIf(f -> String.valueOf(f.getID_BOOK()).equals(String.valueOf(code)))) {
           throw new IllegalArgumentException("Book not removed.");
       }
        return removeBook;
    }

    public void findBook(String search) {
        List<Book> resultSearch = bookList
                .stream()
                .filter(b -> b.getName().contains(search)
                        || b.getAuthor().contains(search)
                        || String.valueOf(b.getID_BOOK()).equals(search))
                .toList();

        if (resultSearch.isEmpty()) {
            throw new NoSuchElementException("Book not found.");
        }

        //TODO TESTE
//        bookList.stream()
//                .filter(b -> b.getName().contains(search)
//                        || b.getAuthor().contains(search)
//                        || String.valueOf(b.getID_BOOK()).equals(search))
//                .forEach(System.out::println);

        resultSearch.forEach(System.out::println);
    }

    public void listBook() {
        bookList.forEach(System.out::println);
    }

    private void validationBook(String v1, String v2, String v3) {
        if (!v1.matches("[a-zA-Z\\d\\s]{1,40}")) {
            throw new IllegalArgumentException("Name invalid.");
        }

        if (!v2.matches("[a-zA-Z\\d\\s(.,)?]{3,}")) {
            throw new IllegalArgumentException("Synopsis invalid.");
        }

        if (!v3.matches("[a-zA-Z\\s(-,|)?]{4,50}")) {
            throw new IllegalArgumentException("Author invalid.");
        }
    }
}
