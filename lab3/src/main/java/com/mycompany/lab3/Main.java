package com.mycompany.lab3;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {

    public static void main(String[] args) {

        try {

            Car car = new Car("Toyota", 2);

            car.setModelName("Model1", "Camry");

            car.setModelName("Model2", "Land Cruizer 300");

            car.setModelPrice("Camry", 500000);

            car.setModelPrice("Land Cruizer 300", 320000);

            Motorcycle motorcycle = new Motorcycle("Velodrinn", 2);

            motorcycle.setModelName("Model1", "Tishina");

            motorcycle.setModelName("Model2", "TishinaRs");

            motorcycle.setModelPrice("Tishina", 12000);

            motorcycle.setModelPrice("TishinaRs", 16000);

            System.out.println("ИСХОДНОЕ АВТО");

            printVehicle(car);

            System.out.println();

            System.out.println("ИСХОДНЫЙ МОТОЦИКЛ");

            printVehicle(motorcycle);

            System.out.println();

            System.out.println("БАЙТОВЫЙ ВЫВОД");

            FileOutputStream fileOutputStream = new FileOutputStream("vehicle.dat");

            VehicleUtils.outputVehicle(car, fileOutputStream);

            fileOutputStream.close();

            System.out.println("записано в vehicle.dat");

            System.out.println();

            System.out.println("БАЙТОВЫЙ ВВОД");

            FileInputStream fileInputStream = new FileInputStream("vehicle.dat");

            Vehicle loadedCar = VehicleUtils.inputVehicle(fileInputStream);

            fileInputStream.close();

            System.out.println("прочитано из vehicle.dat:");

            printVehicle(loadedCar);

            System.out.println();

            System.out.println("СИМВОЛЬНЫЙ ВЫВОД");

            FileWriter fileWriter = new FileWriter("vehicle.txt");

            VehicleUtils.writeVehicle(motorcycle, fileWriter);

            fileWriter.close();

            System.out.println("записано в vehicle.txt");

            System.out.println();

            System.out.println("СИМВОЛЬНЫЙ ВВОД");

            FileReader fileReader = new FileReader("vehicle.txt");

            Vehicle loadedMotorcycle = VehicleUtils.readVehicle(fileReader);

            fileReader.close();

            System.out.println("прочитано из vehicle.txt:");

            printVehicle(loadedMotorcycle);

            System.out.println();

            System.out.println("ВЫВОД В SYSTEM.OUT");

            VehicleUtils.writeVehicle(car, new OutputStreamWriter(System.out));

            System.out.println();

            System.out.println("СЕРИАЛИЗАЦИЯ: АВТО");

            VehicleUtils.serializeVehicle(car, "car.ser");

            System.out.println("сериализовано в car.ser");

            Vehicle restoredCar = VehicleUtils.deserializeVehicle("car.ser");

            System.out.println("десериализовано из car.ser:");

            printVehicle(restoredCar);

            System.out.println("Результат сравнения: " + VehicleUtils.compareVehicles(car, restoredCar));

            System.out.println();

            System.out.println("СЕРИАЛИЗАЦИЯ: МОТОЦИКЛ");

            VehicleUtils.serializeVehicle(motorcycle, "motorcycle.ser");

            System.out.println("сериализовано в motorcycle.ser");

            Vehicle restoredMotorcycle = VehicleUtils.deserializeVehicle("motorcycle.ser");

            System.out.println("десериализовано из motorcycle.ser:");

            printVehicle(restoredMotorcycle);

            System.out.println("Результат сравнения: " + VehicleUtils.compareVehicles(motorcycle, restoredMotorcycle));

            System.out.println();

            // Ввод с клавиатуры убрали: данные больше не вводятся вручную,
            // объект сразу записывается в файл через сериализацию.
            // Проверить чтение из System.in можно, запустив программу так:
            // java -cp bin com.mycompany.lab3.Main < vehicle.txt

            System.out.println("ПРОГРАММА ЗАВЕРШЕНА");

        } catch (IOException | ClassNotFoundException | DuplicateModelNameException | NoSuchModelNameException e) {

            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void printVehicle(Vehicle vehicle) {

        System.out.println("Марка: " + vehicle.getBrand());

        System.out.println("Количество моделей: " + vehicle.getSize());

        String[] names = vehicle.getModelNames();

        double[] prices = vehicle.getModelPrices();

        for (int i = 0; i < vehicle.getSize(); i++) {

            System.out.println("Модель: " + names[i] + ", Цена: " + prices[i]);
        }

        System.out.println("Средняя цена: " + VehicleUtils.getAveragePrice(vehicle));
    }
}