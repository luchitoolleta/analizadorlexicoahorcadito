import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws Exception {
        String codigo = Files.readString(Path.of("Ahorcadito.java"));

        AnalizadorLexico analizador = new AnalizadorLexico(codigo);
        ArrayList<Token> tokens = analizador.analizar();

        for (Token t : tokens) {
            System.out.println(t);
        }

        System.out.println("tokens: " + tokens.size());
    }
}