import java.util.*;
/** Solução de referência do exercício 7: Fatorial. */
public class Solucao {
    public static void main(String[] args) {
        int n = 5;
        long resultado = 1; for(int i=2;i<=n;i++) resultado = Math.multiplyExact(resultado,i);
        System.out.println("Resultado: " + resultado);
    }

}
