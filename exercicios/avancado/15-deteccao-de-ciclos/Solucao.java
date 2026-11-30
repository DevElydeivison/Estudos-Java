import java.util.*;
/** Solução de referência do exercício 45: Detecção de ciclos. */
public class Solucao {
    public static void main(String[] args) {

        java.util.Map<Integer,java.util.List<Integer>> g=java.util.Map.of(1,java.util.List.of(2),2,java.util.List.of(3),3,java.util.List.of(1));java.util.Set<Integer> visitados=new java.util.HashSet<>(),pilha=new java.util.HashSet<>();boolean resultado=temCiclo(1,g,visitados,pilha);
        System.out.println("Resultado: " + resultado);
    }

    static boolean temCiclo(int n, java.util.Map<Integer,java.util.List<Integer>> g, java.util.Set<Integer> vistos, java.util.Set<Integer> pilha) {
        if(pilha.contains(n)) return true;
        if(!vistos.add(n)) return false;
        pilha.add(n);
        for(int prox:g.getOrDefault(n,java.util.List.of())) if(temCiclo(prox,g,vistos,pilha)) return true;
        pilha.remove(n);
        return false;
    }

}
