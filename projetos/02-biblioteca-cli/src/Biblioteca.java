import java.util.*;
/** Projeto 2: catálogo e empréstimos em memória, com regras de domínio. */
public class Biblioteca {
 public record Livro(String isbn, String titulo) { public Livro { if(isbn==null || isbn.isBlank() || titulo==null || titulo.isBlank()) throw new IllegalArgumentException("Dados inválidos"); } }
 private final Map<String,Livro> livros = new LinkedHashMap<>();
 private final Set<String> emprestados = new HashSet<>();
 public void cadastrar(Livro livro) { if(livros.putIfAbsent(livro.isbn(),livro)!=null) throw new IllegalArgumentException("ISBN duplicado"); }
 public void emprestar(String isbn) { if(!livros.containsKey(isbn) || !emprestados.add(isbn)) throw new IllegalStateException("Livro indisponível"); }
 public void devolver(String isbn) { if(!emprestados.remove(isbn)) throw new IllegalStateException("Livro não emprestado"); }
 public boolean disponivel(String isbn) { return livros.containsKey(isbn) && !emprestados.contains(isbn); }
 public List<Livro> listar() { return List.copyOf(livros.values()); }
 public static void main(String[] args) { Biblioteca b=new Biblioteca();b.cadastrar(new Livro("978-1","Java na prática"));b.emprestar("978-1");System.out.println("Disponível? "+b.disponivel("978-1"));b.devolver("978-1");System.out.println("Disponível? "+b.disponivel("978-1")); }
}
