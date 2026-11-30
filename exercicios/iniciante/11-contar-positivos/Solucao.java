import java.util.*;
/** Solução de referência do exercício 11: Contar positivos. */
public class Solucao {
    public static void main(String[] args) {
        int[] valores = {-2, 0, 3, 5};
        long resultado = java.util.Arrays.stream(valores).filter(x -> x > 0).count();
        System.out.println("Resultado: " + resultado);
    }

}
