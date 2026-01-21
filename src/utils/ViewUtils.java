package utils;

import java.io.Serializable;

import static io.Output.write;

public final class ViewUtils implements Serializable {

    private ViewUtils() {}

    public static void viewAccess() {
        write("""
                -------------------
                [1] Access Libary
                [2] Create Account
                [3] Exit
                -------------------""", true);
    }

    public static void viewLibary() {
        write("""
                -------------------
                [1] Insert new book
                [2] Manager book
                [3] Find book
                [4] List from book
                [5] Logs of system
                [6] Exit
                -------------------""", true);
    }

    public static void viewManagerBook() {
        write("""
                -------------------
                [1] Edit book
                [2] Remove book
                [3] Exit
                -------------------""", true);
    }

    public static void viewLine() {
        write("-------------------", true);
    }

}
