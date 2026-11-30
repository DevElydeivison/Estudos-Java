import java.math.*;
public class FinanceiroTest {
 public static void main(String[] args) {
  Financeiro f = new Financeiro();
  f.adicionar(new Financeiro.Lancamento("Entrada", new BigDecimal("100.00"), Financeiro.Tipo.RECEITA));
  f.adicionar(new Financeiro.Lancamento("Saída", new BigDecimal("40.50"), Financeiro.Tipo.DESPESA));
  if(f.saldo().compareTo(new BigDecimal("59.50"))!=0) throw new AssertionError("Saldo incorreto");
  try { f.adicionar(new Financeiro.Lancamento("Inválido", BigDecimal.ZERO, Financeiro.Tipo.RECEITA)); throw new AssertionError("Deveria rejeitar zero"); } catch(IllegalArgumentException esperado) {}
  System.out.println("FinanceiroTest OK");
 }
}
