package com.mycompany.lab3;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Main {

    public static void main(String[] args) {

        if (args.length >= 4) {
            runReflectionTask(args);
            return;
        }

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

            // System.out.println("БАЙТОВЫЙ ВЫВОД");

            // FileOutputStream fileOutputStream = new FileOutputStream("vehicle.dat");

            // VehicleUtils.outputVehicle(car, fileOutputStream);

            // fileOutputStream.close();

            // System.out.println("записано в vehicle.dat");

            // System.out.println();

            // System.out.println("БАЙТОВЫЙ ВВОД");

            // FileInputStream fileInputStream = new FileInputStream("vehicle.dat");

            // Vehicle loadedCar = VehicleUtils.inputVehicle(fileInputStream);

            // fileInputStream.close();

            // System.out.println("прочитано из vehicle.dat:");

            // printVehicle(loadedCar);

            // System.out.println();

            // System.out.println("СИМВОЛЬНЫЙ ВЫВОД");

            // FileWriter fileWriter = new FileWriter("vehicle.txt");

            // VehicleUtils.writeVehicle(motorcycle, fileWriter);

            // fileWriter.close();

            // System.out.println("записано в vehicle.txt");

            // System.out.println();

            // System.out.println("СИМВОЛЬНЫЙ ВВОД");

            // FileReader fileReader = new FileReader("vehicle.txt");

            // Vehicle loadedMotorcycle = VehicleUtils.readVehicle(fileReader);

            // fileReader.close();

            // System.out.println("прочитано из vehicle.txt:");

            // printVehicle(loadedMotorcycle);

            // System.out.println();

            // System.out.println("ВЫВОД В SYSTEM.OUT");

            // VehicleUtils.writeVehicle(car, new OutputStreamWriter(System.out));

            // System.out.println();

            // System.out.println("СЕРИАЛИЗАЦИЯ: АВТО");

            // VehicleUtils.serializeVehicle(car, "car.ser");

            // System.out.println("сериализовано в car.ser");

            // Vehicle restoredCar = VehicleUtils.deserializeVehicle("car.ser");

            // System.out.println("десериализовано из car.ser:");

            // printVehicle(restoredCar);

            // System.out.println("Результат сравнения: " + VehicleUtils.compareVehicles(car, restoredCar));

            // System.out.println();

            // System.out.println("СЕРИАЛИЗАЦИЯ: МОТОЦИКЛ");

            // VehicleUtils.serializeVehicle(motorcycle, "motorcycle.ser");

            // System.out.println("сериализовано в motorcycle.ser");

            // Vehicle restoredMotorcycle = VehicleUtils.deserializeVehicle("motorcycle.ser");

            // System.out.println("десериализовано из motorcycle.ser:");

            // printVehicle(restoredMotorcycle);

            // System.out.println("Результат сравнения: " + VehicleUtils.compareVehicles(motorcycle, restoredMotorcycle));

            // System.out.println();

            // System.out.println("СТРОКОВОЕ ПРЕДСТАВЛЕНИЕ: АВТОМОБИЛЬ");

            // System.out.println(car);

            // System.out.println();

            // System.out.println("СТРОКОВОЕ ПРЕДСТАВЛЕНИЕ: МОТОЦИКЛ");

            // System.out.println(motorcycle);

            // System.out.println();

            // System.out.println("EQUALS И HASHCODE: АВТОМОБИЛЬ");

            // Car carCopy = car.clone();

            // System.out.println("Оригинал и копия — разные объекты: " + (car != carCopy));

            // System.out.println("equals до изменения: " + car.equals(carCopy));

            // System.out.println("hashCode оригинала: " + car.hashCode());

            // System.out.println("hashCode копии: " + carCopy.hashCode());

            // System.out.println("car.equals(null): " + car.equals(null));

            // System.out.println("car.equals(\"text\"): " + car.equals("text"));

            // System.out.println();

            // System.out.println("ГЛУБОКОЕ КЛОНИРОВАНИЕ: АВТОМОБИЛЬ");

            // System.out.println("Цена Camry у оригинала до изменения копии: " + car.getModelPrice("Camry"));

            // carCopy.setModelPrice("Camry", 1);

            // System.out.println("Цена Camry у копии после изменения: " + carCopy.getModelPrice("Camry"));

            // System.out.println("Цена Camry у оригинала после изменения копии: " + car.getModelPrice("Camry"));

            // System.out.println("equals после изменения: " + car.equals(carCopy));

            // System.out.println();

            // System.out.println("EQUALS И HASHCODE: МОТОЦИКЛ");

            // Motorcycle motorcycleCopy = motorcycle.clone();

            // System.out.println("Оригинал и копия — разные объекты: " + (motorcycle != motorcycleCopy));

            // System.out.println("equals до изменения: " + motorcycle.equals(motorcycleCopy));

            // System.out.println("hashCode оригинала: " + motorcycle.hashCode());

            // System.out.println("hashCode копии: " + motorcycleCopy.hashCode());

            // System.out.println();

            // System.out.println("ГЛУБОКОЕ КЛОНИРОВАНИЕ: МОТОЦИКЛ");

            // System.out.println("Размер оригинала до изменения копии: " + motorcycle.getSize());

            // motorcycleCopy.setModelPrice("Tishina", 1);

            // motorcycleCopy.addModel("NewModel", 100);

            // System.out.println("Цена Tishina у копии после изменения: " + motorcycleCopy.getModelPrice("Tishina"));

            // System.out.println("Цена Tishina у оригинала после изменения копии: " + motorcycle.getModelPrice("Tishina"));

            // System.out.println("Размер копии после добавления модели: " + motorcycleCopy.getSize());

            // System.out.println("Размер оригинала после добавления модели в копию: " + motorcycle.getSize());

            // System.out.println("equals после изменения: " + motorcycle.equals(motorcycleCopy));

            // System.out.println();

            // System.out.println("EQUALS: АВТОМОБИЛЬ И МОТОЦИКЛ С ОДИНАКОВЫМИ ДАННЫМИ");

            // Motorcycle carAsMotorcycle = new Motorcycle("Toyota", 0);

            // carAsMotorcycle.addModel("Camry", 500000);

            // carAsMotorcycle.addModel("Land Cruizer 300", 320000);

            // System.out.println("car.equals(carAsMotorcycle): " + car.equals(carAsMotorcycle));

            // System.out.println("carAsMotorcycle.equals(car): " + carAsMotorcycle.equals(car));

            // System.out.println("hashCode car: " + car.hashCode());

            // System.out.println("hashCode carAsMotorcycle: " + carAsMotorcycle.hashCode());

            // System.out.println();
            System.out.println();
            System.out.println("СОЗДАНИЕ ТРАНСПОРТНОГО СРЕДСТВА ЧЕРЕЗ РЕФЛЕКСИЮ");

            Vehicle scooter = new Scooter("tisinlt", 2);
            Vehicle quadBike = new QuadBike("qtishina", 2);
            Vehicle moped = new Moped("tishinabmz", 2);

            System.out.println(scooter);
            System.out.println(quadBike);
            System.out.println(moped);

            Vehicle createdScooter = VehicleUtils.createVehicle("Suzuki", 3, scooter);

            System.out.println("Создано через рефлексию:");
            System.out.println(createdScooter);

            System.out.println();
            System.out.println("ред SCOOTER");

            Scooter testScooter = new Scooter("ScooterBrand", 2);

            System.out.println("До:");
            System.out.println(testScooter);

            testScooter.setBrand("NewBrand");
            testScooter.setModelName("Model1", "NewModel");
            testScooter.setModelPrice("NewModel", 12345.5);
            testScooter.addModel("Extra", 9999.99);
            testScooter.removeModel("Model2");

            System.out.println("После:");
            System.out.println(testScooter);

            System.out.println();
            System.out.println("ред QUADBIKE");

            QuadBike testQuadBike = new QuadBike("QuadBikeBrand", 2);

            System.out.println("До ");
            System.out.println(testQuadBike);

            testQuadBike.setBrand("NewBrand");
            testQuadBike.setModelName("Model1", "NewModel");
            testQuadBike.setModelPrice("NewModel", 12345.5);
            testQuadBike.addModel("Extra", 9999.99);
            testQuadBike.removeModel("Model2");

            System.out.println("После ");
            System.out.println(testQuadBike);

            System.out.println();
            System.out.println("ред MOPED");

            Moped testMoped = new Moped("MopedBrand", 2);

            System.out.println("До ");
            System.out.println(testMoped);

            testMoped.setBrand("NewBrand");
            testMoped.setModelName("Model1", "NewModel");
            testMoped.setModelPrice("NewModel", 12345.5);
            testMoped.addModel("Extra", 9999.99);
            testMoped.removeModel("Model2");

            System.out.println("После ");
            System.out.println(testMoped);

            System.out.println();
            System.out.println("ЗАДАНИЕ 6: СРЕДНЯЯ ЦЕНА ПО МАССИВУ");

            System.out.println(
                    VehicleUtils.getAveragePrice(car, motorcycle, scooter, quadBike, moped));

            System.out.println();
            System.out.println("ЗАДАНИЕ 7: ТЕКСТОВЫЙ ВВОД/ВЫВОД");

            FileWriter textWriter = new FileWriter("scooter.txt");
            VehicleUtils.writeVehicle(scooter, textWriter);
            textWriter.close();

            FileReader textReader = new FileReader("scooter.txt");
            Vehicle loadedScooter = VehicleUtils.readVehicle(textReader);
            textReader.close();

            System.out.println(loadedScooter);

            System.out.println();
          

            FileOutputStream binaryOut = new FileOutputStream("scooter.dat");
            VehicleUtils.outputVehicle(scooter, binaryOut);
            binaryOut.close();

            FileInputStream binaryIn = new FileInputStream("scooter.dat");
            Vehicle loadedFromBinary = VehicleUtils.inputVehicle(binaryIn);
            binaryIn.close();

            System.out.println(loadedFromBinary);
        } catch (IOException | DuplicateModelNameException | NoSuchModelNameException e) {

            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void runReflectionTask(String[] args) {

        System.out.println("ЗАДАНИЕ 1: ВЫЗОВ МЕТОДА ЧЕРЕЗ РЕФЛЕКСИЮ");

        String className = args[0];
        String methodName = args[1];
        String modelName = args[2];

        double price;

        try {
            price = Double.parseDouble(args[3]);
        } catch (NumberFormatException e) {
            System.out.println("Цена должна быть числом: " + args[3]);
            return;
        }

        try {
            Class<?> clazz = Class.forName(className);
            Object vehicle = clazz.getDeclaredConstructor().newInstance();

            Method method = clazz.getMethod(methodName, String.class, double.class);
            Object result = method.invoke(vehicle, modelName, price);

            System.out.println("Результат метода: " + result);
            System.out.println(vehicle);

        } catch (ClassNotFoundException e) {
            System.out.println("Класс не найден: " + className);
        } catch (NoSuchMethodException e) {
            System.out.println("Метод не найден: " + methodName + "(String, double)");
        } catch (InvocationTargetException e) {
            System.out.println("Метод выбросил исключение: " + e.getCause());
        } catch (ReflectiveOperationException e) {
            System.out.println("Ошибка рефлексии: " + e);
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
//javac -encoding UTF-8 -d out src/main/java/com/mycompany/lab3/*.java
//java -cp out com.mycompany.lab3.Main com.mycompany.lab3.Car setModelPrice Model1 99999
//тесты к коллекциям