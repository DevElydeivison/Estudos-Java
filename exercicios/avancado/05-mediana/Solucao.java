import java.util.*;
/** Solução de referência do exercício 35: Mediana. */
public class Solucao {
    public static void main(String[] args) {
        java.util.List<Double> valores=java.util.List.of(3.0,1.0,2.0,4.0);
        double[] ord=valores.stream().mapToDouble(Double::doubleValue).sorted().toArray();double resultado=ord.length%2==1?ord[ord.length/2]:(ord[ord.length/2-1]+ord[ord.length/2])/2;
        System.out.println("Resultado: " + resultado);
    }

}
