import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class WebApp {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 5056), 0);

        server.createContext("/", e -> {
            String result = "";
            String query = e.getRequestURI().getQuery();
            if (query != null) {
                try {
                    String[] parts = query.substring(query.indexOf('=') + 1).split("[, +]+");
                    double[] grades = new double[parts.length];
                    for (int i = 0; i < parts.length; i++) {
                        grades[i] = Double.parseDouble(parts[i]);
                        if (!(grades[i] >= 0 && grades[i] <= 100)) throw new NumberFormatException();
                    }
                    GradeService service = new GradeService();
                    double avg = service.average(grades);
                    result = "<p>Орташа балл: <b>" + String.format("%.1f", avg) + "</b></p>"
                            + "<p>Ең жоғары балл: <b>" + service.max(grades) + "</b></p>"
                            + "<p>GPA (4.0): <b>" + String.format("%.2f", service.calculateGPA(avg, 4.0)) + "</b></p>";
                } catch (NumberFormatException ex) {
                    result = "<p>Бағаларды 0-100 арасында жазыңыз.</p>";
                }
            }
            String page = "<meta charset='utf-8'><body style='font-family:Arial;text-align:center;background:#eef2f7'>"
                    + "<h2>Студент бағалары</h2><form><input name='g' placeholder='90, 85, 95' required> "
                    + "<button>Есептеу</button></form>" + result;
            byte[] data = page.getBytes("UTF-8");
            e.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            e.sendResponseHeaders(200, data.length);
            try (OutputStream out = e.getResponseBody()) {
                out.write(data);
            }
        });

        server.start();
        System.out.println("Site: http://localhost:5056");
    }
}