import java.util.*;
/** Solução de referência do exercício 8: Contar vogais. */
public class Solucao {
    public static void main(String[] args) {
        String texto = "Java";
        long resultado = texto.toLowerCase(java.util.Locale.ROOT).chars().filter(ch -> "aeiou".indexOf(ch)>=0).count();
        System.out.println("Resultado: " + resultado);
    }

}
