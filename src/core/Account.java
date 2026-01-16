package core;

import exception.CredentialAuthenticationException;
import java.util.*;

import static io.Output.write;
import static utils.ViewUtils.viewLine;

public class Account {
    private final List<Functionary> functionaryList = new ArrayList<>();

    public Functionary accessFunctionary(String cpf, String password) {
        validation(cpf, password);

        Functionary functionary = functionaryList
                .stream()
                .filter(f -> f.getCpf().equals(cpf))
                .filter(f -> f.getPassword().equals(password))
                .findFirst()
                .orElseThrow(() -> new CredentialAuthenticationException("CPF/Password incorrect's."));

        //TODO PANEL ADMIN

        return functionary;
    }

    public void findFunctionary(String cpf, Functionary functionaryValid) {
        if (!cpf.equals(functionaryValid.getCpf())) {
            throw new CredentialAuthenticationException("This CPF is different from Login.");
        }
    }

    public Functionary createFunctionary(String name, String cpf, String password) {
        validation(name, cpf, password);

        if (functionaryList
                .stream()
                .anyMatch(f -> f.getCpf().equals(cpf))
        ) {
            throw new IllegalArgumentException("This CPF already exist in system.");
        }

        boolean admin = false;
        Functionary newFunctionary = new Functionary(name, cpf, password, admin);
        functionaryList.add(newFunctionary);

        viewLine();
        write(newFunctionary);

        return newFunctionary;
    }

    private void validation(String v1, String v2, String v3) {
        if (!(v1.matches("[a-zA-Z\\s]{3,30}"))) {
            throw new IllegalArgumentException("Name invalid.");
        }

        if (!v2.matches("\\d{3}\\d{3}\\d{3}\\d{2}")) {
            throw new IllegalArgumentException("CPF invalid.");
        }

        if (!v3.matches("\\d{4}")) {
            throw new IllegalArgumentException("Password invalid.");
        }
    }

    private void validation(String v1, String v2) {
        if (!v1.matches("\\d{3}\\d{3}\\d{3}\\d{2}")) {
            throw new IllegalArgumentException("CPF format invalid.");
        }

        if (!v2.matches("\\d{4}")) {
            throw new IllegalArgumentException("Password format invalid.");
        }
    }
}
