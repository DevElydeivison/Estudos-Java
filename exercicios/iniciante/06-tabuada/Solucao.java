import java.util.*;
/** Solução de referência do exercício 6: Tabuada. */
public class Solucao {
    public static void main(String[] args) {
        int n = 7;
        StringBuilder resultado = new StringBuilder(); for (int i=1;i<=10;i++) resultado.append(n).append(" x ").append(i).append(" = ").append(n*i).append("\n");
        System.out.println("Resultado: " + resultado);
    }

}
