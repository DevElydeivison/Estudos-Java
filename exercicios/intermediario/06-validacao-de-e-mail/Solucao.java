import java.util.*;
/** Solução de referência do exercício 21: Validação de e-mail. */
public class Solucao {
    public static void main(String[] args) {
        String email = "a@b.com";
        boolean resultado = email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
        System.out.println("Resultado: " + resultado);
    }

}
