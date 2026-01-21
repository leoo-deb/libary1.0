package utils;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class SerializationUtils implements Serializable {

    private SerializationUtils() {}

    public static void toFile(Object mainLibary, Path path) {
        Path dataTemp = Path.of("bin", "datas.tmp");

        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(dataTemp))) {
            oos.writeObject(mainLibary);
        } catch (IOException e) {
            throw new RuntimeException();
        }

        try {
            Files.copy(dataTemp, path, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static Object fromFile(Path path) {
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(path))) {
            return ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
