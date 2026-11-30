import java.util.*;
/** Solução de referência do exercício 32: Validador de parênteses. */
public class Solucao {
    public static void main(String[] args) {
        String texto="(())()";
        int saldo=0;boolean resultado=true;for(char ch:texto.toCharArray()){if(ch=='(')saldo++;else if(ch==')'&&--saldo<0){resultado=false;break;}}resultado=resultado&&saldo==0;
        System.out.println("Resultado: " + resultado);
    }

}
