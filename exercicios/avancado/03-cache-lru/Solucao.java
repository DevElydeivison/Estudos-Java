import java.util.*;
/** Solução de referência do exercício 33: Cache LRU. */
public class Solucao {
    public static void main(String[] args) {

        java.util.Map<Integer,String> resultado=new java.util.LinkedHashMap<>(4,0.75f,true){protected boolean removeEldestEntry(java.util.Map.Entry<Integer,String> e){return size()>2;}};resultado.put(1,"A");resultado.put(2,"B");resultado.get(1);resultado.put(3,"C");
        System.out.println("Resultado: " + resultado);
    }

}
