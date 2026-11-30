import java.util.*;
/** Solução de referência do exercício 13: Remover duplicados. */
public class Solucao {
    public static void main(String[] args) {
        java.util.List<Integer> valores = java.util.List.of(2,1,2,3);
        java.util.List<Integer> resultado = new java.util.ArrayList<>(new java.util.LinkedHashSet<>(valores));
        System.out.println("Resultado: " + resultado);
    }

}
