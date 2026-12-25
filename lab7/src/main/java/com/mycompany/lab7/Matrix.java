package com.mycompany.lab7;

import java.io.Serializable;
import java.util.Locale;
import java.util.Random;

public class Matrix implements Serializable {

    private final double[][] elements;

    public Matrix(int rows, int columns) {
        if (rows <= 0 || columns <= 0) {
            throw new IllegalArgumentException(
                    "Размеры матрицы должны быть положительными");
        }

        elements = new double[rows][columns];

        Random random = new Random();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                elements[i][j] = random.nextInt(201) - 100;
            }
        }
    }

    public int getRows() {
        return elements.length;
    }

    public int getColumns() {
        return elements[0].length;
    }

    public double getElement(int row, int column) {
        checkIndexes(row, column);
        return elements[row][column];
    }

    public void setElement(int row, int column, double value) {
        checkIndexes(row, column);
        elements[row][column] = value;
    }

    private void checkIndexes(int row, int column) {
        if (row < 0 || row >= getRows() || column < 0 || column >= getColumns()) {
            throw new IndexOutOfBoundsException(
                    "Индекс за пределами матрицы");
        }
    }

    public static double sumOddElements(Matrix matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Матрицы нет");
        }

        double sum = 0;

        for (double[] row : matrix.elements) {
            for (double value : row) {
                if (value == Math.rint(value) && Math.abs(value % 2) == 1.0) {
                    sum += value;
                }
            }
        }

        return sum;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < getRows(); i++) {
            for (int j = 0; j < getColumns(); j++) {
                if (j > 0) {
                    builder.append(" ");
                }
                builder.append(String.format(Locale.US, "%8.2f", elements[i][j]));
            }
            if (i < getRows() - 1) {
                builder.append(System.lineSeparator());
            }
        }
        return builder.toString();
    }
}
