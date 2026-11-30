import java.util.*;
/** Solução de referência do exercício 17: Ordenar pessoas. */
public class Solucao {
    public static void main(String[] args) {
        java.util.List<String> nomes = java.util.List.of("Bia","Ana","Alex");
        java.util.List<String> resultado = nomes.stream().sorted(java.util.Comparator.comparingInt(String::length).thenComparing(java.util.Comparator.naturalOrder())).toList();
        System.out.println("Resultado: " + resultado);
    }

}
