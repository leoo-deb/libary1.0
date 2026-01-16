package core;

import exception.CredentialAuthenticationException;
import utils.LogSystemUtil;

import static io.Input.reader;
import static io.Output.write;
import static utils.ViewUtils.*;

public class MainLibary {
    private final Account account = new Account();
    private final Libary libary = new Libary();
    private final LogSystemUtil logs = new LogSystemUtil(account, libary);

    public void menuAccess() {
        int op;
        do {
            viewAccess();
            op = Integer.parseInt(reader(">"));

            switch (op) {
                case 1:
                    String cpf = reader("CPF:");
                    String password = reader("Password:");

                    try {
                        Functionary functionaryAccess = account.accessFunctionary(cpf, password);
                        write("SUCCESS: Login successful. Welcome " + functionaryAccess.getName());
                        accessLibary(functionaryAccess);
                    } catch (CredentialAuthenticationException e) {
                        write("ERROR: " + e.getMessage());
                    }
                    break;

                case 2:
                    viewLine();
                    String newName = reader("New name:").toUpperCase();
                    String newCPF = reader("New CPF:");
                    String newPassword = reader("New password:");

                    try {
                        Functionary newFunctionary = account.createFunctionary(newName, newCPF, newPassword);
                    } catch (IllegalArgumentException e) {
                        viewLine();
                        write("ERROR: " + e.getMessage());
                    }
                    break;

                case 3:
                    break;
                default:
                    write("ERROR: Value invalid.");
            }
        } while (op != 3);
    }

    private void accessLibary(Functionary functionary) {
        viewLibary();
        int op = Integer.parseInt(reader(">"));
        String enter;

        if (op == 1) {
            do {
                String name, synopsis, author;

                viewLine();
                name = reader("Name:");
                synopsis = reader("Synopsis:");
                author = reader("Author:");
                viewLine();

                String cpfValidation = reader("CPF:");
                try {
                    account.findFunctionary(cpfValidation, functionary);
                } catch (CredentialAuthenticationException e) {
                    viewLine();
                    write("ERROR: " + e.getMessage());
                    break;
                }
                viewLine();

                Book newBook = libary.addBook(name, synopsis, author, functionary);
                logs.logInsert(functionary, newBook);

                write(newBook);
                write("Functionary: " + functionary.getName());
                viewLine();

                write("Press (ENTER) to return to home", false);
                enter = reader("");
            } while (!enter.isBlank());
        }
    }
}
