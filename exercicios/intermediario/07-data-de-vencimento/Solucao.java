import java.util.*;
/** Solução de referência do exercício 22: Data de vencimento. */
public class Solucao {
    public static void main(String[] args) {
        java.time.LocalDate inicio = java.time.LocalDate.of(2026,1,1), fim = inicio.plusDays(15);
        long resultado = java.time.temporal.ChronoUnit.DAYS.between(inicio,fim);
        System.out.println("Resultado: " + resultado);
    }

}
