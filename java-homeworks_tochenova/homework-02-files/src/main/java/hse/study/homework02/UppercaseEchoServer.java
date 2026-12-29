package hse.study.homework02;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public final class UppercaseEchoServer {
    public static void main(String[] args) throws IOException {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : 5000;
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("Uppercase echo server: port " + port);
            while (!Thread.currentThread().isInterrupted()) {
                try (Socket socket = server.accept();
                     BufferedReader reader = new BufferedReader(new InputStreamReader(
                             socket.getInputStream(), StandardCharsets.UTF_8));
                     BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(
                             socket.getOutputStream(), StandardCharsets.UTF_8))) {
                    String text;
                    while ((text = reader.readLine()) != null) {
                        writer.write(text.toUpperCase(Locale.ROOT));
                        writer.newLine();
                        writer.flush();
                    }
                }
            }
        }
    }
}
