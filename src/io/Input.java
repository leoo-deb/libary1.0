package io;

import java.util.Scanner;

public final class Input {

    private Input() {}

    public static String reader(String message) {
        if (message != null) {
            Output.write(message + " ", false);
        }
        return new Scanner(System.in).nextLine();
    }

}
