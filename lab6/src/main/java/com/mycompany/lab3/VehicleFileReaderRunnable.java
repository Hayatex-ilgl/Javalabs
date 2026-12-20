package com.mycompany.lab3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;

public class VehicleFileReaderRunnable implements Runnable {

    private String fileName;
    private BlockingQueue<Vehicle> queue;

    public VehicleFileReaderRunnable(String fileName, BlockingQueue<Vehicle> queue) {
        this.fileName = fileName;
        this.queue = queue;
    }

    @Override
    public void run() {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String brand = reader.readLine();

            if (brand == null || brand.trim().isEmpty()) {
                throw new IOException("В файле не указана марка: " + fileName);
            }

            Vehicle vehicle = new Car(brand.trim(), 2);
            queue.put(vehicle);
            System.out.println("В очередь добавлено транспортное средство: " + brand.trim());
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла " + fileName + ": " + e.getMessage());
        } catch (DuplicateModelNameException e) {
            System.out.println("Не удалось создать транспортное средство: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
