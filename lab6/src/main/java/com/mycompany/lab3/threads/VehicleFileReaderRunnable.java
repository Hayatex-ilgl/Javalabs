package com.mycompany.lab3.threads;

import com.mycompany.lab3.Car;
import com.mycompany.lab3.Vehicle;
import com.mycompany.lab3.exceptions.DuplicateModelNameException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;

public class VehicleFileReaderRunnable implements Runnable {

    private final String _fileName;
    private final BlockingQueue<Vehicle> _queue;

    public VehicleFileReaderRunnable(String fileName, BlockingQueue<Vehicle> queue) {
        _fileName = fileName;
        _queue = queue;
    }

    @Override
    public void run() {
        try (BufferedReader reader = new BufferedReader(new FileReader(_fileName))) {
            String brand = reader.readLine();

            if (brand == null || brand.trim().isEmpty()) {
                throw new IOException("В файле не указана марка: " + _fileName);
            }

            Vehicle vehicle = new Car(brand.trim(), 0);
            _queue.put(vehicle);
            System.out.println(Thread.currentThread().getName()
                    + " положил в очередь: " + brand.trim());
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла " + _fileName + ": " + e.getMessage());
        } catch (DuplicateModelNameException e) {
            System.out.println("Не удалось создать транспортное средство: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
