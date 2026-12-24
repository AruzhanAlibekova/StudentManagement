import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class StudentController {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 8080), 0);

                server.createContext("/student", e -> send(e, "S001 Aruzhan"));

        server.setExecutor(null);

                server.createContext("/grades", e -> send(e, "90, 85, 95"));

        server.start();
        System.out.println("Server: http://localhost:8080");
    }

    private static void send(HttpExchange e, String text) throws IOException {
        byte[] data = text.getBytes();
        e.sendResponseHeaders(200, data.length);
        try (OutputStream out = e.getResponseBody()) {
            out.write(data);
        }
    }
}