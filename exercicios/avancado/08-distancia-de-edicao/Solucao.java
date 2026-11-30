import java.util.*;
/** Solução de referência do exercício 38: Distância de edição. */
public class Solucao {
    public static void main(String[] args) {
        String a="gato",b="pato";
        int[][] dp=new int[a.length()+1][b.length()+1];for(int i=0;i<=a.length();i++)dp[i][0]=i;for(int j=0;j<=b.length();j++)dp[0][j]=j;for(int i=1;i<=a.length();i++)for(int j=1;j<=b.length();j++)dp[i][j]=Math.min(Math.min(dp[i-1][j]+1,dp[i][j-1]+1),dp[i-1][j-1]+(a.charAt(i-1)==b.charAt(j-1)?0:1));int resultado=dp[a.length()][b.length()];
        System.out.println("Resultado: " + resultado);
    }

}
