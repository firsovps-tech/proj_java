import java.io.*;
import java.net.*;
import java.util.concurrent.*;

public class PoolServer {
    public static void main(String[] args) throws IOException {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try (ServerSocket server = new ServerSocket(8081)) {
            while (true) {
                Socket socket = server.accept();
                pool.submit(() -> handle(socket));
            }
        }
    }

    static void handle(Socket socket) {
        try (socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), "UTF-8"));
             PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), "UTF-8"), true)) {
            String line;
            while ((line = in.readLine()) != null) out.println("echo: " + line);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
