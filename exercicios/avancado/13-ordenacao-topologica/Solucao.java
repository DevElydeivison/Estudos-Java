import java.util.*;
/** Solução de referência do exercício 43: Ordenação topológica. */
public class Solucao {
    public static void main(String[] args) {

        java.util.Map<String,java.util.List<String>> g=java.util.Map.of("A",java.util.List.of("B"),"B",java.util.List.of("C"),"C",java.util.List.of());java.util.Map<String,Integer> grau=new java.util.HashMap<>();g.keySet().forEach(k->grau.put(k,0));g.values().forEach(v->v.forEach(k->grau.merge(k,1,Integer::sum)));java.util.Deque<String> fila=new java.util.ArrayDeque<>();grau.forEach((k,v)->{if(v==0)fila.add(k);});java.util.List<String> resultado=new java.util.ArrayList<>();while(!fila.isEmpty()){String x=fila.remove();resultado.add(x);for(String y:g.get(x))if(grau.merge(y,-1,Integer::sum)==0)fila.add(y);}if(resultado.size()!=g.size())throw new IllegalStateException("Ciclo");
        System.out.println("Resultado: " + resultado);
    }

}
