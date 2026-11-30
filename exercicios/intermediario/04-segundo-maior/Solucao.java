import java.util.*;
/** Solução de referência do exercício 19: Segundo maior. */
public class Solucao {
    public static void main(String[] args) {
        java.util.List<Integer> valores = java.util.List.of(2,9,9,4);
        int resultado = valores.stream().distinct().sorted(java.util.Comparator.reverseOrder()).skip(1).findFirst().orElseThrow();
        System.out.println("Resultado: " + resultado);
    }

}
