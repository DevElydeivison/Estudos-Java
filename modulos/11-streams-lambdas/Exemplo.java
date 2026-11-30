import java.util.*;

/** Demonstração: Lambdas, Optional e Stream API. */
public class Exemplo {
    public static void main(String[] args) {
        long pares = java.util.stream.IntStream.rangeClosed(1, 10).filter(n -> n % 2 == 0).count();
        System.out.println("Exemplo 11 executado.");
    }
}
