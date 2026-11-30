import java.util.*;
/** Solução de referência do exercício 16: Frequência de palavras. */
public class Solucao {
    public static void main(String[] args) {
        String frase = "java java python";
        java.util.Map<String,Long> resultado = java.util.Arrays.stream(frase.toLowerCase(java.util.Locale.ROOT).split("\\s+")).collect(java.util.stream.Collectors.groupingBy(x->x,java.util.LinkedHashMap::new,java.util.stream.Collectors.counting()));
        System.out.println("Resultado: " + resultado);
    }

}
