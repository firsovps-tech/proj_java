package hse.study.homework03;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.*;

public final class ThreadPoolClientServer {
    public static void main(String[] args) throws IOException {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : 5001;
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("Server port " + port + ", pool size 2");
            while (true) {
                Socket client = server.accept();
                pool.submit(() -> handle(client));
            }
        } finally {
            pool.shutdown();
        }
    }

    private static void handle(Socket client) {
        try (client;
             BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream(), StandardCharsets.UTF_8));
             BufferedWriter out = new BufferedWriter(new OutputStreamWriter(client.getOutputStream(), StandardCharsets.UTF_8))) {
            String message = in.readLine();
            out.write("Ответ: " + message);
            out.newLine();
            out.flush();
        } catch (IOException e) {
            System.err.println("Client error: " + e.getMessage());
        }
    }
}
