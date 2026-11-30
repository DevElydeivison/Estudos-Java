import java.util.*;
/** Solução de referência do exercício 20: Anagrama. */
public class Solucao {
    public static void main(String[] args) {
        String a = "amor", b = "roma";
        char[] aa=a.toLowerCase().toCharArray(), bb=b.toLowerCase().toCharArray();java.util.Arrays.sort(aa);java.util.Arrays.sort(bb);boolean resultado=java.util.Arrays.equals(aa,bb);
        System.out.println("Resultado: " + resultado);
    }

}
