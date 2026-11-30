import java.util.*;
/** Solução de referência do exercício 10: Média de notas. */
public class Solucao {
    public static void main(String[] args) {
        double[] notas = {7, 8, 9};
        double resultado = java.util.Arrays.stream(notas).average().orElseThrow();
        System.out.println("Resultado: " + resultado);
    }

}
