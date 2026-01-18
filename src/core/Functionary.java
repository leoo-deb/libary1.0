package core;

import java.io.Serializable;

public class Functionary implements Serializable {
    private final String name;
    private final String cpf;
    private final String password;
    private final boolean admin;

    private final long ID_USER;
    private static long numberID = 1;

    Functionary(String name, String cpf, String password, boolean admin) {
        this.name = name;
        this.cpf = cpf;
        this.password = password;
        this.admin = admin;
        this.ID_USER = numberID++;

    }

    public String getCpf() {
        return cpf;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public long getID_USER() {
        return ID_USER;
    }

    public boolean isAdmin() {
        return admin;
    }

    @Override
    public String toString() {
        return String.format("""
                Functionary Information's:
                Name: %s
                CPF: %s
                ID: %d""",name, cpf, ID_USER);
    }
}
