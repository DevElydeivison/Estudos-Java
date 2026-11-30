import java.util.*;
/** Solução de referência do exercício 40: Caminho mínimo em grade. */
public class Solucao {
    public static void main(String[] args) {
        int[][] m={{1,3,1},{1,5,1},{4,2,1}};
        int[][] dp=new int[m.length][m[0].length];for(int i=0;i<m.length;i++)for(int j=0;j<m[0].length;j++)dp[i][j]=m[i][j]+(i==0&&j==0?0:i==0?dp[i][j-1]:j==0?dp[i-1][j]:Math.min(dp[i-1][j],dp[i][j-1]));int resultado=dp[m.length-1][m[0].length-1];
        System.out.println("Resultado: " + resultado);
    }

}
