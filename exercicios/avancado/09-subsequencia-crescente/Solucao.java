import java.util.*;
/** Solução de referência do exercício 39: Subsequência crescente. */
public class Solucao {
    public static void main(String[] args) {
        int[] v={3,1,2,5,4};
        int[] dp=new int[v.length];int resultado=0;for(int i=0;i<v.length;i++){dp[i]=1;for(int j=0;j<i;j++)if(v[j]<v[i])dp[i]=Math.max(dp[i],dp[j]+1);resultado=Math.max(resultado,dp[i]);}
        System.out.println("Resultado: " + resultado);
    }

}
