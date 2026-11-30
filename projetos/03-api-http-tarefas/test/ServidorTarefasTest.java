import com.sun.net.httpserver.HttpServer;
import java.net.*;
import java.net.http.*;
public class ServidorTarefasTest {
 public static void main(String[] args) throws Exception {
  HttpServer server=new ServidorTarefas().iniciar(0);
  try {
   int port=server.getAddress().getPort();HttpClient client=HttpClient.newHttpClient();
   URI uri=URI.create("http://127.0.0.1:"+port+"/tarefas");
   var post=client.send(HttpRequest.newBuilder(uri).POST(HttpRequest.BodyPublishers.ofString("Estudar Java")).build(),HttpResponse.BodyHandlers.ofString());
   if(post.statusCode()!=201)throw new AssertionError("POST falhou");
   var get=client.send(HttpRequest.newBuilder(uri).GET().build(),HttpResponse.BodyHandlers.ofString());
   if(get.statusCode()!=200 || !get.body().contains("Estudar Java"))throw new AssertionError("GET falhou");
   System.out.println("ServidorTarefasTest OK");
  } finally { server.stop(0); }
 }
}
