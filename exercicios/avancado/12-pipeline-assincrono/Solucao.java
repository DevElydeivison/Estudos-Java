import java.util.*;
/** Solução de referência do exercício 42: Pipeline assíncrono. */
public class Solucao {
    public static void main(String[] args) {

        java.util.concurrent.CompletableFuture<Integer> futuro=java.util.concurrent.CompletableFuture.supplyAsync(()->21).thenApply(x->x*2);int resultado=futuro.join();
        System.out.println("Resultado: " + resultado);
    }

}
