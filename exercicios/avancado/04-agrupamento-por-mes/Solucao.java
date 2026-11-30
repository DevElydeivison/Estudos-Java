import java.util.*;
/** Solução de referência do exercício 34: Agrupamento por mês. */
public class Solucao {
    public static void main(String[] args) {
        java.util.List<java.time.LocalDate> datas=java.util.List.of(java.time.LocalDate.of(2026,1,2),java.time.LocalDate.of(2026,1,9));
        java.util.Map<java.time.YearMonth,Long> resultado=datas.stream().collect(java.util.stream.Collectors.groupingBy(java.time.YearMonth::from,java.util.stream.Collectors.counting()));
        System.out.println("Resultado: " + resultado);
    }

}
