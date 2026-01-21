package core;

import exception.CredentialAuthenticationException;

import java.io.Serializable;
import java.util.*;
import static io.Output.write;
import static utils.ValidateUtil.*;
import static utils.ViewUtils.*;

public class Account implements Serializable {
    private final List<Functionary> functionaryList = new ArrayList<>();

    // Método que retorna um Funcionário se, somente se, as validações de existência
    // retornarem TRUE conforme o .filter() da Stream.
    public Functionary accessFunctionary(String cpf, String password) {

        // Validar se o cpf e a senha está com o padrão de mensagem proposto.
        validationTwo(cpf, password);

        try {
            write("INFO: Validation credentials..");
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        Functionary functionary = functionaryList
                .stream()
                .filter(f -> f.getCpf().equals(cpf)) // Filtra se o CPF digitado é igual ao func. da lista
                .filter(f -> f.getPassword().equals(password)) // Após a filtragem acima, verifica a senha
                .findFirst() // Pega o primeiro da lista que está conforme os filtros acima
                .orElseThrow(() -> new CredentialAuthenticationException("CPF/Password incorrect's."));
        write("SUCCESS: Login successful. Welcome " + functionary.getName());

        //TODO PANEL ADMIN

        return functionary;
    }

    // Método que cria uma conta de um funcionário se, somente se, as validações de criações
    // retornarem TRUE conforme o .filter() da Stream.
    public Functionary createFunctionary(String name, String cpf, String password) {
        try {
            write("INFO: Verification CPF and password..");
            Thread.sleep(1000);
            write("INFO: Validation credentials..");
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // Validações de regex
        validationThree(name, cpf, password);
        functionaryList
                .stream()
                .filter(f -> f.getCpf().equals(cpf)) // Verifica se já existe CPF digitado.
                .findFirst() // Recupera o primeiro
                .ifPresentOrElse(f -> {
                    throw new IllegalArgumentException("This CPF already exist in system."); // Lança uma excessão
                    },
                        () -> System.out.print("")); // Caso não encontre nenhum funcionário com o mesmo CPF, prossegue o código

        boolean admin = false;
        Functionary newFunctionary = new Functionary(name, cpf, password, admin); // Cria o funcionário
        functionaryList.add(newFunctionary);
        write("SUCCESS: Account create successfully.");
        viewLine();

        return newFunctionary;
    }

}
