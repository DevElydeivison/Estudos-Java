import java.util.*;
/** Solução de referência do exercício 15: Número primo. */
public class Solucao {
    public static void main(String[] args) {
        int n = 29;
        boolean resultado = n >= 2; for(int i=2;i<=n/i;i++) if(n%i==0){resultado=false;break;}
        System.out.println("Resultado: " + resultado);
    }

}
