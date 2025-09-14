import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.file.*;
import java.util.*;
import org.json.JSONArray;
import org.json.JSONObject;

public class Main {
    private static List<Question> questions = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        // Load questions from JSON
        loadQuestions();

        // Start HTTP server on port 8000
        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);
        server.createContext("/question", new QuestionHandler());
        server.setExecutor(null);
        System.out.println("Server running at http://localhost:8000/question");
        server.start();
    }

    private static void loadQuestions() throws IOException {
        String jsonStr = Files.readString(Paths.get("src/questions.json"));
        JSONArray arr = new JSONArray(jsonStr);
        for (int i = 0; i < arr.length(); i++) {
            JSONObject obj = arr.getJSONObject(i);
            questions.add(new Question(obj.getString("question"), obj.getString("answer")));
        }
    }

    static class QuestionHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // Pick random question
            Random rand = new Random();
            Question q = questions.get(rand.nextInt(questions.size()));

            // Build JSON response
            String response = "{ \"question\": \"" + q.getQuestion() + "\", " +
                              "\"answer\": \"" + q.getAnswer() + "\" }";

            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.getBytes().length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        }
    }
}
