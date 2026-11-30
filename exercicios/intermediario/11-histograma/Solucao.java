import java.util.*;
/** Solução de referência do exercício 26: Histograma. */
public class Solucao {
    public static void main(String[] args) {
        String texto = "banana";
        java.util.Map<Integer,Long> resultado = texto.codePoints().filter(c->!Character.isWhitespace(c)).boxed().collect(java.util.stream.Collectors.groupingBy(x->x,java.util.TreeMap::new,java.util.stream.Collectors.counting()));
        System.out.println("Resultado: " + resultado);
    }

}
