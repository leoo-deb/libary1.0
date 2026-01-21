import core.MainLibary;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import static utils.SerializationUtils.*;

public class LiberyApp implements Serializable {
    public static void main(String[] args) {
        Path destiny = Path.of("bin", "saves.bin");

        // Na primeira execução, o arquivo .bin é criado assim que o programa para, assim
        // salvando as informações sem perde-las na próxima execução.
        if (Files.exists(destiny)) {
            MainLibary mainLibary = (MainLibary) fromFile(destiny); // (Des-Serialização)
            mainLibary.menuAccess();

            toFile(mainLibary, destiny);
        } else { // Só acontece na primeira execução
            MainLibary ml = new MainLibary(); // Objeto criado na primeira execução
            ml.menuAccess(); // Fazendo as ações, criar conta, salvar logs, add livros e etc

            toFile(ml, destiny); // Momento em que se sai do objeto e salva as informações no arquivo (Serialização)
        }
    }
}