import com.sun.net.httpserver.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
/** Projeto 3: API HTTP educacional com armazenamento em memória. */
public class ServidorTarefas {
 private final Map<Integer,String> tarefas = new ConcurrentHashMap<>();
 private final AtomicInteger sequencia = new AtomicInteger();
 public HttpServer iniciar(int porta) throws IOException {
  HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1",porta),0);
  server.createContext("/tarefas", exchange -> {
   try {
    String metodo = exchange.getRequestMethod();
    if("GET".equals(metodo)) {
     StringBuilder json = new StringBuilder("[");
     boolean primeiro=true;
     for(var entry:new TreeMap<>(tarefas).entrySet()) {
      if(!primeiro)json.append(',');primeiro=false;
      json.append("{\"id\":").append(entry.getKey()).append(",\"descricao\":\"").append(escape(entry.getValue())).append("\"}");
     }
     responder(exchange,200,json.append(']').toString());
    } else if("POST".equals(metodo)) {
     byte[] body=exchange.getRequestBody().readNBytes(4097);
     if(body.length>4096) { responder(exchange,413,"{\"erro\":\"Corpo muito grande\"}");return; }
     String descricao=new String(body,StandardCharsets.UTF_8).trim();
     if(descricao.isBlank()) { responder(exchange,400,"{\"erro\":\"Descrição vazia\"}");return; }
     int id=sequencia.incrementAndGet();tarefas.put(id,descricao);
     responder(exchange,201,"{\"id\":"+id+"}");
    } else { exchange.getResponseHeaders().set("Allow","GET, POST");responder(exchange,405,"{\"erro\":\"Método não permitido\"}"); }
   } catch(Exception e) { responder(exchange,500,"{\"erro\":\"Falha interna\"}"); }
  });
  server.setExecutor(Executors.newVirtualThreadPerTaskExecutor());
  server.start();return server;
 }
 private static String escape(String s) { return s.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r").replace("\t","\\t"); }
 private static void responder(HttpExchange e,int status,String corpo) throws IOException { byte[] bytes=corpo.getBytes(StandardCharsets.UTF_8);e.getResponseHeaders().set("Content-Type","application/json; charset=utf-8");e.sendResponseHeaders(status,bytes.length);try(OutputStream out=e.getResponseBody()){out.write(bytes);} }
 public static void main(String[] args) throws IOException { int porta=args.length>0?Integer.parseInt(args[0]):8080;new ServidorTarefas().iniciar(porta);System.out.println("API em http://127.0.0.1:"+porta+"/tarefas"); }
}
