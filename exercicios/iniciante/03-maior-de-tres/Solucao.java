import java.util.*;
/** Solução de referência do exercício 3: Maior de três. */
public class Solucao {
    public static void main(String[] args) {
        int a = 2, b = 9, c = 4;
        int resultado = Math.max(a, Math.max(b, c));
        System.out.println("Resultado: " + resultado);
    }

}
