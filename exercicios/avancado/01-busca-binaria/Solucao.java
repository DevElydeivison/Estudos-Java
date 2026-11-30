import java.util.*;
/** Solução de referência do exercício 31: Busca binária. */
public class Solucao {
    public static void main(String[] args) {
        int[] valores={1,3,5,7};int alvo=5;
        int lo=0,hi=valores.length-1,resultado=-1;while(lo<=hi){int mid=lo+(hi-lo)/2;if(valores[mid]==alvo){resultado=mid;break;}if(valores[mid]<alvo)lo=mid+1;else hi=mid-1;}
        System.out.println("Resultado: " + resultado);
    }

}
