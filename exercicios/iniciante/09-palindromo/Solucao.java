import java.util.*;
/** Solução de referência do exercício 9: Palíndromo. */
public class Solucao {
    public static void main(String[] args) {
        String texto = "Ame a ema";
        String limpo = texto.replaceAll("\\s+", "").toLowerCase(java.util.Locale.ROOT); boolean resultado = limpo.contentEquals(new StringBuilder(limpo).reverse());
        System.out.println("Resultado: " + resultado);
    }

}
