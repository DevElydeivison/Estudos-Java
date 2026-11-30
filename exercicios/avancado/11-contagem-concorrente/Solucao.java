import java.util.*;
/** Solução de referência do exercício 41: Contagem concorrente. */
public class Solucao {
    public static void main(String[] args) {

        java.util.concurrent.atomic.AtomicInteger contador=new java.util.concurrent.atomic.AtomicInteger();java.util.stream.IntStream.range(0,1000).parallel().forEach(i->contador.incrementAndGet());int resultado=contador.get();
        System.out.println("Resultado: " + resultado);
    }

}
