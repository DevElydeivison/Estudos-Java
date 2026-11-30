import java.util.*;
/** Solução de referência do exercício 36: Produto cartesiano. */
public class Solucao {
    public static void main(String[] args) {
        java.util.List<Integer> a=java.util.List.of(1,2),b=java.util.List.of(3,4);
        java.util.List<String> resultado=a.stream().flatMap(x->b.stream().map(y->x+":"+y)).toList();
        System.out.println("Resultado: " + resultado);
    }

}
