package com.mycompany.lab7.server;

import com.mycompany.lab7.Matrix;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class MatrixRequestHandler implements Runnable {

    private final Socket socket;

    public MatrixRequestHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (Socket clientSocket = socket;
             ObjectInputStream in = new ObjectInputStream(clientSocket.getInputStream())) {

            Object object = in.readObject();

            if (!(object instanceof Matrix)) {
                throw new IOException("Получен объект неверного типа");
            }

            Matrix matrix = (Matrix) object;

            System.out.println(
                    "Поток " + Thread.currentThread().getName()
                            + ": обработка матрицы "
                            + matrix.getRows() + "x" + matrix.getColumns());

            double sum = Matrix.sumOddElements(matrix);

            try (ObjectOutputStream out = new ObjectOutputStream(clientSocket.getOutputStream())) {
                out.writeObject(sum);
                out.flush();
                System.out.println(
                        "Поток " + Thread.currentThread().getName()
                                + ": отправлена сумма " + sum);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Ошибка обработки запроса: " + e.getMessage());
        }
    }
}
