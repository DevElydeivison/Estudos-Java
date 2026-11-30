import java.util.*;

/** Demonstração: Exceções e tratamento de erros. */
public class Exemplo {
    public static void main(String[] args) {
        try { Integer.parseInt("12"); } catch (NumberFormatException e) { System.err.println(e.getMessage()); }
        System.out.println("Exemplo 09 executado.");
    }
}
