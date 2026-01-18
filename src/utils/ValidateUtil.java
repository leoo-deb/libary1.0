package utils;

import core.Functionary;
import exception.CredentialAuthenticationException;

import java.io.Serializable;

public final class ValidateUtil implements Serializable {

    private ValidateUtil() {}

    public static void validationCPF(String cpf, Functionary functionaryValid) {
        if (!cpf.equals(functionaryValid.getCpf())) {
            throw new CredentialAuthenticationException("This CPF is different from Login.");
        }
    }

    public static void validationThree(String v1, String v2, String v3) {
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

    public static void validationTwo(String v1, String v2) {
        if (!v1.matches("\\d{3}\\d{3}\\d{3}\\d{2}")) {
            throw new IllegalArgumentException("CPF format invalid.");
        }

        if (!v2.matches("\\d{4}")) {
            throw new IllegalArgumentException("Password format invalid.");
        }
    }
}
