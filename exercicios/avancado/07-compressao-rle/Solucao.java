import java.util.*;
/** Solução de referência do exercício 37: Compressão RLE. */
public class Solucao {
    public static void main(String[] args) {
        String texto="aaabbc";
        StringBuilder resultado=new StringBuilder();for(int i=0;i<texto.length();){int j=i+1;while(j<texto.length()&&texto.charAt(j)==texto.charAt(i))j++;resultado.append(texto.charAt(i)).append(j-i);i=j;}
        System.out.println("Resultado: " + resultado);
    }

}
