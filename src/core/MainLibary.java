package core;

import exception.CredentialAuthenticationException;
import utils.LogSystemUtil;
import java.io.Serializable;
import java.util.NoSuchElementException;
import static io.Input.reader;
import static io.Output.write;
import static utils.ValidateUtil.validationCPF;
import static utils.ViewUtils.*;

public class MainLibary implements Serializable {
    private final Account account = new Account();
    private final Libary libary = new Libary();

    public void menuAccess() {
        String enter;
        int op;
        do {
            viewAccess();
            op = Integer.parseInt(reader(">"));

            switch (op) {
                case 1:
                    String cpf = reader("CPF:");
                    String password = reader("Password:");

                    try {
                        accessLibary(account.accessFunctionary(cpf, password));
                    } catch (CredentialAuthenticationException | IllegalArgumentException e) {
                        viewLine();
                        write("ERROR: " + e.getMessage());
                    }
                    break;

                case 2:
                    do {
                        viewLine();
                        String newName = reader("New name:").toUpperCase();
                        String newCPF = reader("New CPF:");
                        String newPassword = reader("New password:");

                        try {
                            viewLine();
                            write(account.createFunctionary(newName, newCPF, newPassword));
                            viewLine();
                        } catch (IllegalArgumentException e) {
                            viewLine();
                            write("ERROR: " + e.getMessage());
                            break;
                        }
                        write("Press (ENTER) to return to home", false);
                        enter = reader("");
                    } while (!enter.isBlank());
                    break;

                case 3:
                    break;
                default:
                    viewLine();
                    write("ERROR: Value invalid.");
            }
        } while (op != 3);
    }

    private void accessLibary(Functionary functionary) {
        String enter;
        int op;

        do {
            viewLibary();
            op = Integer.parseInt(reader(">"));

            if (op == 1) {
                do {
                    String name, synopsis, author;

                    viewLine();
                    name = reader("Name:");
                    synopsis = reader("Synopsis:");
                    author = reader("Author:");
                    viewLine();

                    String passwordValidation = reader("Confirm password:");
                    try {
                        validationCPF(passwordValidation, functionary);
                        viewLine();
                    } catch (CredentialAuthenticationException e) {
                        viewLine();
                        write("ERROR: " + e.getMessage());
                        break;
                    }

                    try {
                        Book newBook = libary.addBook(name, synopsis, author, functionary);
                        write(newBook);
                        viewLine();
                    } catch (IllegalArgumentException e) {
                        write("ERROR: " + e.getMessage());
                        break;
                    }

                    write("Press (ENTER) to return to home", false);
                    enter = reader("");
                } while (!enter.isBlank());
            }

            if (op == 2) {
                int managerChoice;
                do {
                    viewManagerBook();
                    managerChoice = Integer.parseInt(reader(">"));

                    if (managerChoice == 1) {
                        String search = reader("Enter the book code:\n>");
                        do {
                            try {
                                viewLine();
                                libary.findWithCode(search);
                                viewLine();
                            } catch (NoSuchElementException e) {
                                viewLine();
                                write("ERROR: " + e.getMessage());
                                break;
                            }
                            String confirm = reader("Do you really want to edit this book?\n>").toUpperCase();
                            viewLine();

                            if (confirm.equals("S")
                                    || confirm.equals("SIM")
                                    || confirm.equals("Y")
                                    || confirm.equals("YES")) {

                                String confirmPassword = reader("Confirm password:\n>");
                                try {
                                    validationCPF(confirmPassword, functionary);
                                    viewLine();
                                } catch (CredentialAuthenticationException e) {
                                    viewLine();
                                    write("ERROR: " + e.getMessage());
                                    break;
                                }

                                String name = reader("Ender new name:\n>");
                                String synopses = reader("Ender new synopses:\n>");
                                String author = reader("Ender new author:\n>");

                                try {
                                    libary.setterBook(search, name, synopses, author, functionary);
                                } catch (IllegalArgumentException e) {
                                    write("ERROR: " + e.getMessage());
                                    break;
                                }
                                write("SUCCESS: Edition successfully completed.");
                            } else {
                                break;
                            }
                            write("Press (ENTER) to return to home", false);
                            enter = reader("");
                        } while (!enter.isBlank());
                    }

                    if (managerChoice == 2) {
                        do {
                        String search = reader("Enter the book code:\n>");
                            try {
                                libary.findWithCode(search);
                                viewLine();
                            } catch (NoSuchElementException e) {
                                viewLine();
                                write("ERROR: " + e.getMessage());
                                break;
                            }
                            String confirm = reader("WARN: Do you really want to remove this book?\n>").toUpperCase();
                            viewLine();

                            if (confirm.equals("S")
                                    || confirm.equals("SIM")
                                    || confirm.equals("Y")
                                    || confirm.equals("YES")) {

                                String confirmPassword = reader("Confirm password:\n>");
                                try {
                                    validationCPF(confirmPassword, functionary);
                                    viewLine();
                                } catch (CredentialAuthenticationException e) {
                                    viewLine();
                                    write("ERROR: " + e.getMessage());
                                    break;
                                }

                                try {
                                    libary.removerBook(search, functionary);
                                } catch (IllegalArgumentException e) {
                                    write("ERROR: " + e.getMessage());
                                    break;
                                }
                                write("SUCCESS: Removal successfully completed.");
                            } else {
                                break;
                            }
                            write("Press (ENTER) to return to home", false);
                            enter = reader("");
                        } while (!enter.isBlank());
                    }
                } while (managerChoice != 3);


            }

            if (op == 3) {
                String search = reader("Search by title, author, or book code:\n>");
                do {
                    try {
                        libary.findBook(search);
                        viewLine();
                    } catch (NoSuchElementException e) {
                        viewLine();
                        write("ERROR: " + e.getMessage());
                        break;
                    }
                    write("Do you want to perform a new search?");
                    enter = reader(">").toUpperCase();
                } while (!enter.equals("N"));
            }

            if (op == 4) {
                do {
                    try {
                        libary.listBook();
                        viewLine();
                    } catch (NoSuchElementException e) {
                        write("ERROR: " + e.getMessage());
                        break;
                    }
                    write("Press (ENTER) to return to home", false);
                    enter = reader("");
                } while (!enter.isBlank());
            }

            if (op == 5) {
                do {
                    try {
                        libary.listLogsSystem();
                    } catch (NoSuchElementException e) {
                        write("ERROR: " + e.getMessage());
                        break;
                    }
                    write("Press (ENTER) to return to home", false);
                    enter = reader("");
                } while (!enter.isBlank());
            }
        } while (op != 6);
    }
}
