package com.mycompany.lab7.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ParallelServer {

    private static final int DEFAULT_PORT = 5000;

    public static void main(String[] args) {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : DEFAULT_PORT;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Параллельный сервер запущен на порту " + port);

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println(
                        "Подключён клиент: " + socket.getInetAddress().getHostAddress());
                new Thread(new MatrixRequestHandler(socket)).start();
            }
        } catch (IOException e) {
            System.err.println("Ошибка сервера: " + e.getMessage());
        }
    }
}
