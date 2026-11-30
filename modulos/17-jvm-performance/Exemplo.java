import java.util.*;

/** Demonstração: Memória, garbage collector e profiling. */
public class Exemplo {
    public static void main(String[] args) {
        Runtime rt = Runtime.getRuntime(); long livre = rt.freeMemory();
        System.out.println("Exemplo 17 executado.");
    }
}
