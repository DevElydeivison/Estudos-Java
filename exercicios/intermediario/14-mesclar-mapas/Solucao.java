import java.util.*;
/** Solução de referência do exercício 29: Mesclar mapas. */
public class Solucao {
    public static void main(String[] args) {
        java.util.Map<String,Integer> a=java.util.Map.of("A",2),b=java.util.Map.of("A",3,"B",1);
        java.util.Map<String,Integer> resultado = new java.util.HashMap<>(a);b.forEach((k,v)->resultado.merge(k,v,Integer::sum));
        System.out.println("Resultado: " + resultado);
    }

}
