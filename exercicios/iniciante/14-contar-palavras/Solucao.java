import java.util.*;
/** Solução de referência do exercício 14: Contar palavras. */
public class Solucao {
    public static void main(String[] args) {
        String texto = "Java é legal";
        int resultado = texto.isBlank() ? 0 : texto.trim().split("\\s+").length;
        System.out.println("Resultado: " + resultado);
    }

}
