import java.math.*;
import java.util.*;
/** Projeto 1: lançamentos imutáveis, totais exatos e validação. */
public class Financeiro {
    public record Lancamento(String descricao, BigDecimal valor, Tipo tipo) {
        public Lancamento { Objects.requireNonNull(descricao); Objects.requireNonNull(valor); Objects.requireNonNull(tipo); if(descricao.isBlank() || valor.signum()<=0) throw new IllegalArgumentException("Lançamento inválido"); }
    }
    public enum Tipo { RECEITA, DESPESA }
    private final List<Lancamento> lancamentos = new ArrayList<>();
    public void adicionar(Lancamento lancamento) { lancamentos.add(Objects.requireNonNull(lancamento)); }
    public List<Lancamento> listar() { return List.copyOf(lancamentos); }
    public BigDecimal saldo() { return lancamentos.stream().map(l -> l.tipo()==Tipo.RECEITA ? l.valor() : l.valor().negate()).reduce(BigDecimal.ZERO, BigDecimal::add); }
    public static void main(String[] args) {
        Financeiro app = new Financeiro();
        app.adicionar(new Lancamento("Salário", new BigDecimal("3000.00"), Tipo.RECEITA));
        app.adicionar(new Lancamento("Aluguel", new BigDecimal("900.00"), Tipo.DESPESA));
        System.out.println("Saldo: R$ " + app.saldo());
    }
}
