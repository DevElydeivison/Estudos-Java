import java.util.*;
/** Solução de referência do exercício 27: Paginação. */
public class Solucao {
    public static void main(String[] args) {
        java.util.List<Integer> valores = java.util.List.of(1,2,3,4,5);int pagina=1,tamanho=2;
        int inicio = Math.min(pagina*tamanho, valores.size());java.util.List<Integer> resultado = valores.subList(inicio,Math.min(inicio+tamanho,valores.size()));
        System.out.println("Resultado: " + resultado);
    }

}
