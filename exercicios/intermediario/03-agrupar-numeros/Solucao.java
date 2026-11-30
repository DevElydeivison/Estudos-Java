import java.util.*;
/** Solução de referência do exercício 18: Agrupar números. */
public class Solucao {
    public static void main(String[] args) {
        java.util.List<Integer> valores = java.util.List.of(1,2,3,4);
        java.util.Map<String,java.util.List<Integer>> resultado = valores.stream().collect(java.util.stream.Collectors.groupingBy(x -> x%2==0 ? "par":"impar"));
        System.out.println("Resultado: " + resultado);
    }

}
