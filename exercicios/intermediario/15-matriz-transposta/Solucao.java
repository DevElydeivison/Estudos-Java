import java.util.*;
/** Solução de referência do exercício 30: Matriz transposta. */
public class Solucao {
    public static void main(String[] args) {
        int[][] m={{1,2,3},{4,5,6}};
        int[][] resultado = new int[m[0].length][m.length];for(int i=0;i<m.length;i++)for(int j=0;j<m[0].length;j++)resultado[j][i]=m[i][j];
        System.out.println("Resultado: " + resultado);
    }

}
