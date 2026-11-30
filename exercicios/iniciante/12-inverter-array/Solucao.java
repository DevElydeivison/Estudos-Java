import java.util.*;
/** Solução de referência do exercício 12: Inverter array. */
public class Solucao {
    public static void main(String[] args) {
        int[] valores = {1,2,3};
        int[] resultado = valores.clone(); for(int i=0,j=resultado.length-1;i<j;i++,j--){int t=resultado[i];resultado[i]=resultado[j];resultado[j]=t;}
        System.out.println("Resultado: " + resultado);
    }

}
