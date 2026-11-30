import java.util.*;
/** Solução de referência do exercício 23: Desconto monetário. */
public class Solucao {
    public static void main(String[] args) {
        java.math.BigDecimal preco = new java.math.BigDecimal("99.90"), taxa = new java.math.BigDecimal("0.10");
        java.math.BigDecimal resultado = preco.multiply(java.math.BigDecimal.ONE.subtract(taxa)).setScale(2,java.math.RoundingMode.HALF_UP);
        System.out.println("Resultado: " + resultado);
    }

}
