import java.util.*;
/** Solução de referência do exercício 44: Trie de prefixos. */
public class Solucao {
    public static void main(String[] args) {
        java.util.List<String> palavras=java.util.List.of("java","javascript","python");String prefixo="java";
        long resultado=palavras.stream().filter(s->s.startsWith(prefixo)).count();
        System.out.println("Resultado: " + resultado);
    }

}
