package com.mycompany.lab7.client;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Locale;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import com.mycompany.lab7.Matrix;

public class MatrixClient extends JFrame {

    private static final String HOST = "localhost";
    private static final int PORT = 5000;
    private static final int MAX_DIMENSION = 200;

    private final JTextField rowsField = new JTextField();
    private final JTextField columnsField = new JTextField();
    private final JTextArea resultArea = new JTextArea(15, 45);

    public MatrixClient() {
        super("Лабораторная работа №7");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        inputPanel.add(new JLabel("Количество строк:"));
        inputPanel.add(rowsField);
        inputPanel.add(new JLabel("Количество столбцов:"));
        inputPanel.add(columnsField);

        JButton sendButton = new JButton("Получить сумму");
        sendButton.addActionListener(e -> handleRequest());

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(sendButton, BorderLayout.SOUTH);

        resultArea.setEditable(false);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private void handleRequest() {
        Integer rows = parseDimension(rowsField.getText(), "Количество строк");
        if (rows == null) {
            return;
        }

        Integer columns = parseDimension(columnsField.getText(), "Количество столбцов");
        if (columns == null) {
            return;
        }

        Matrix matrix = new Matrix(rows, columns);

        resultArea.setText("Исходная матрица:\n" + matrix + "\n\n");

        try {
            double sum = sendMatrix(matrix);
            resultArea.append(
                    "Сумма нечётных элементов: "
                            + String.format(Locale.US, "%.2f", sum)
                            + "\n");
        } catch (IOException | ClassNotFoundException e) {
            resultArea.append("Ошибка обмена с сервером: " + e.getMessage() + "\n");
            JOptionPane.showMessageDialog(
                    this,
                    "Не удалось получить результат от сервера: " + e.getMessage(),
                    "Ошибка",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private double sendMatrix(Matrix matrix)
            throws IOException, ClassNotFoundException {

        try (Socket socket = new Socket(HOST, PORT);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream())) {

            out.writeObject(matrix);
            out.flush();

            try (ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {
                return (Double) in.readObject();
            }
        }
    }

    private Integer parseDimension(String text, String fieldName) {
        String value = text.trim();

        if (value.isEmpty()) {
            showInputError(fieldName + ": поле не может быть пустым");
            return null;
        }

        if (value.matches(".*\\p{L}.*")) {
            showInputError(fieldName + ": буквы недопустимы, введите целое число");
            return null;
        }

        if (!value.matches("[+-]?\\d+")) {
            showInputError(fieldName + ": введите целое число");
            return null;
        }

        int number;
        try {
            number = Integer.parseInt(value);
        } catch (NumberFormatException e) {
            showInputError(fieldName + ": число слишком большое");
            return null;
        }

        if (number < 0) {
            showInputError(fieldName + ": отрицательное значение недопустимо");
            return null;
        }

        if (number == 0) {
            showInputError(fieldName + ": значение должно быть больше нуля");
            return null;
        }

        if (number > MAX_DIMENSION) {
            showInputError(
                    fieldName + ": значение не должно превышать " + MAX_DIMENSION);
            return null;
        }

        return number;
    }

    private void showInputError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Ошибка ввода",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MatrixClient client = new MatrixClient();
            client.setVisible(true);
        });
    }
}
