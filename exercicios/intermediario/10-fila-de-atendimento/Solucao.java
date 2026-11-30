import java.util.*;
/** Solução de referência do exercício 25: Fila de atendimento. */
public class Solucao {
    public static void main(String[] args) {

        java.util.Deque<String> fila = new java.util.ArrayDeque<>(java.util.List.of("Ana","Bia"));String resultado=fila.removeFirst();
        System.out.println("Resultado: " + resultado);
    }

}
