package com.mycompany.lab4;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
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

            System.out.println("ИСХОДНЫЕ ОБЪЕКТЫ (toString)");

            System.out.println(car);

            System.out.println(motorcycle);

            System.out.println("БАЙТОВЫЙ ПОТОК (DataOutputStream / DataInputStream)");

            FileOutputStream fileOutputStream = new FileOutputStream("vehicle.dat");

            VehicleUtils.outputVehicle(car, fileOutputStream);

            fileOutputStream.close();

            FileInputStream fileInputStream = new FileInputStream("vehicle.dat");

            Vehicle loadedCar = VehicleUtils.inputVehicle(fileInputStream);

            fileInputStream.close();

            System.out.println("прочитано из vehicle.dat:");

            System.out.println(loadedCar);

            System.out.println("сравнение с исходным (equals): " + car.equals(loadedCar));

            System.out.println();

            System.out.println("СИМВОЛЬНЫЙ ПОТОК (PrintWriter / BufferedReader)");

            FileWriter fileWriter = new FileWriter("vehicle.txt");

            VehicleUtils.writeVehicle(motorcycle, fileWriter);

            fileWriter.close();

            FileReader fileReader = new FileReader("vehicle.txt");

            Vehicle loadedMotorcycle = VehicleUtils.readVehicle(fileReader);

            fileReader.close();

            System.out.println("прочитано из vehicle.txt:");

            System.out.println(loadedMotorcycle);

            System.out.println("сравнение с исходным (equals): " + motorcycle.equals(loadedMotorcycle));

            System.out.println();

            System.out.println("ЗАПИСЬ В SYSTEM.OUT");

            VehicleUtils.writeVehicle(car, new OutputStreamWriter(System.out));

            System.out.println();

            System.out.println("ЗАПИСЬ КЛАССА В ФАЙЛ (СЕРИАЛИЗАЦИЯ)");

            // объект записывается в файл целиком вместе со своим классом,
            // поэтому при чтении не нужно ничего вводить:
            // ни тип, ни марку, ни список моделей
            VehicleUtils.serializeVehicle(car, "car.ser");

            VehicleUtils.serializeVehicle(motorcycle, "motorcycle.ser");

            Vehicle savedCar = VehicleUtils.deserializeVehicle("car.ser");

            Vehicle savedMotorcycle = VehicleUtils.deserializeVehicle("motorcycle.ser");

            System.out.println("прочитано из car.ser:");

            System.out.println(savedCar);

            System.out.println("сравнение с исходным (equals): " + car.equals(savedCar));

            System.out.println();

            System.out.println("прочитано из motorcycle.ser:");

            System.out.println(savedMotorcycle);

            System.out.println("сравнение с исходным (equals): " + motorcycle.equals(savedMotorcycle));

            System.out.println();

            System.out.println("КЛОНИРОВАНИЕ");

            Car carCopy = (Car) car.clone();

            Motorcycle motorcycleCopy = (Motorcycle) motorcycle.clone();

            System.out.println("сравнение клонов с оригиналами (equals): "
                    + car.equals(carCopy) + " и " + motorcycle.equals(motorcycleCopy));

            System.out.println("хэш-коды оригинала и клона машины: "
                    + car.hashCode() + " и " + carCopy.hashCode());

            carCopy.setModelPrice("Camry", 999999);

            motorcycleCopy.setModelPrice("Tishina", 999999);

            System.out.println("цена Camry в оригинале: " + car.getModelPrice("Camry"));

            System.out.println("цена Camry в клоне: " + carCopy.getModelPrice("Camry"));

            System.out.println("цена Tishina в оригинале: " + motorcycle.getModelPrice("Tishina"));

            System.out.println("цена Tishina в клоне: " + motorcycleCopy.getModelPrice("Tishina"));

            System.out.println("хэш-коды после изменения клона: "
                    + car.hashCode() + " и " + carCopy.hashCode());

            System.out.println();

            System.out.println("ПРОГРАММА ЗАВЕРШЕНА");

        } catch (IOException | ClassNotFoundException | DuplicateModelNameException
                | NoSuchModelNameException | CloneNotSupportedException e) {

            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}