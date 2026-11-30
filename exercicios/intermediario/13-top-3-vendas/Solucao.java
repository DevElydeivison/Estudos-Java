import java.util.*;
/** Solução de referência do exercício 28: Top 3 vendas. */
public class Solucao {
    public static void main(String[] args) {
        java.util.List<Integer> vendas = java.util.List.of(20,90,40,70);
        java.util.List<Integer> resultado = vendas.stream().sorted(java.util.Comparator.reverseOrder()).limit(3).toList();
        System.out.println("Resultado: " + resultado);
    }

}
