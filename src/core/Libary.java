package core;

import utils.LogSystemUtil;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import static utils.ValidateUtil.validationBook;
import static utils.ViewUtils.viewLine;

public class Libary implements Serializable {
    private final List<Book> bookList = new ArrayList<>();
    private final LogSystemUtil logSystemUtil = new LogSystemUtil();

    // Método que faz a criação de um livro
    public Book addBook(String name, String synopsis, String author, Functionary functionary) {
        // Verifica se já existe um livro com o nome digitado
        if (bookList.stream().anyMatch(b -> b.getName().equals(name))) {
            throw new IllegalArgumentException("This name already exist.");
        }
        validationBook(name, synopsis, author);

        Book newBook = new Book(name, synopsis, author, functionary);
        bookList.add(newBook); // Adiciona o novo livro

        logSystemUtil.logInsert(functionary, newBook); // Manda para a lista de logs
        return newBook;
    }

    // Método que faz a edição de um livro a partir do código do livro
    public void setterBook(String code, String newName, String newSynopsis, String newAuthor, Functionary functionary) {
        validationBook(newName, newSynopsis, newAuthor);

        Book searchBook = bookList.stream()
                .filter(b -> b.code().equals(code)) // Filtra se o código digitado é igual ao do livro
                .findFirst() // Recupera o primeiro
                .orElseThrow(() -> new NoSuchElementException("Book not found.")); // Lança uma excessão caso não ache

        Book setBook = new Book(newName, newSynopsis, newAuthor, functionary);
        bookList.set(bookList.indexOf(searchBook), setBook); // Faz a edição do livro
        logSystemUtil.logSetter(code, functionary, setBook); // Manda para a lista de logs
    }

    // Método que faz a remoção de um livro a partir do código do livro
    public void removerBook(String code, Functionary functionary) {
        Book removeBook = bookList.stream()
                .filter(b -> b.code().equals(code)) // Filtra o livro conforme o código
                .findFirst() // Recupera o primeiro
                .orElseThrow(() -> new NoSuchElementException("Book not found.")); // Caso não ache, lança a excessão

        bookList.removeIf(b -> b.code().equals(code)); // Faz após as validações acima
        logSystemUtil.logRemove(functionary, removeBook); // Manda para a lista de logs
    }

    // Método que faz a busca de livros
    public void findBook(String search) {
        if (!bookList.isEmpty()) {
            bookList.stream()
                    .filter(b -> b.getName().contains(search) // Filtra se a busca digitada contém no nome do livro
                            || b.getAuthor().contains(search) // OU filtra se a busca digitada contém no autor do livro
                            || b.code().equals(search)) // OU fitra se a busca digitada é igual ao código do livro
                    .forEach(b -> { // Lista os livros encontrados
                        viewLine();
                        System.out.println(b);
                    });
        } else { // Lança um excessão se não houver nenhum livro registrado
            throw new NoSuchElementException("No books registered");
        }
    }

    // Faz a busca a partir do código do livro
    public void findWithCode(String code) {
        Book found = bookList
                .stream()
                .filter(b -> b.code().equals(code)) // Filtra se o código digitado é igual à de algum livro
                .findFirst() // Recupera o primeiro
                .orElseThrow(() -> new NoSuchElementException("Book not found.")); // Caso não ache, lança uma excessão

        // Mostra na tela o livro encontrado via código
        System.out.println(found);;
    }

    // Método que faz a listagem de todos os livros registrados
    public void listBook() {
        if (!bookList.isEmpty()) {
            bookList.forEach(b -> {
                viewLine();
                System.out.println(b);
            });
        } else {
            throw new NoSuchElementException("No books registered");
        }
    }

    // Lista de logs
    public void listLogsSystem() {
        logSystemUtil.listLogs();
    }
}
