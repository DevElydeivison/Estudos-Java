import java.util.*;
/** Solução de referência do exercício 24: Interseção de conjuntos. */
public class Solucao {
    public static void main(String[] args) {
        java.util.Set<Integer> a = java.util.Set.of(1,2,3), b = java.util.Set.of(2,3,4);
        java.util.Set<Integer> resultado = new java.util.HashSet<>(a);resultado.retainAll(b);
        System.out.println("Resultado: " + resultado);
    }

}
