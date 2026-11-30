public class BibliotecaTest {
 public static void main(String[] args) {
  Biblioteca b = new Biblioteca(); b.cadastrar(new Biblioteca.Livro("123","Clean Code"));
  if(!b.disponivel("123")) throw new AssertionError();
  b.emprestar("123"); if(b.disponivel("123")) throw new AssertionError();
  try { b.emprestar("123"); throw new AssertionError(); } catch(IllegalStateException esperado) {}
  b.devolver("123"); if(!b.disponivel("123")) throw new AssertionError();
  System.out.println("BibliotecaTest OK");
 }
}
