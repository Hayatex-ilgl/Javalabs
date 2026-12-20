package com.mycompany.lab3;

import com.mycompany.lab3.exceptions.DuplicateModelNameException;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class VehicleUtils {


    public static double getAveragePrice(Vehicle... vehicles) {

        if (vehicles == null) {
            return 0;
        }

        double sum = 0;
        int count = 0;

        for (Vehicle vehicle : vehicles) {
            if (vehicle == null) {
                continue;
            }

            for (double price : vehicle.getModelPrices()) {
                sum += price;
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return sum / count;
    }

    public static void printModelNames(Vehicle vehicle) {

        String[] names = vehicle.getModelNames();

        System.out.println("Модели:");

        for (String name : names) {
            System.out.println(name);
        }
    }

    public static void printModelPrices(Vehicle vehicle) {

        double[] prices = vehicle.getModelPrices();

        System.out.println("Цены:");

        for (double price : prices) {
            System.out.println(price);
        }
    }


    public static Vehicle createVehicle(String brand, int size, Vehicle example) {

        if (example == null) {
            return null;
        }

        try {
            Class<?> clazz = example.getClass();
            Constructor<?> constructor = clazz.getConstructor(String.class, int.class);

            return (Vehicle) constructor.newInstance(brand, size);
        } catch (NoSuchMethodException e) {
            return null;
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(
                    "Не удалось создать объект класса " + example.getClass().getName(), e);
        }
    }

    public static void outputVehicle(Vehicle vehicle, OutputStream out) throws IOException {

        DataOutputStream data = new DataOutputStream(out);

        data.writeUTF(vehicle.getClass().getName());
        data.writeUTF(vehicle.getBrand());

        String[] names = vehicle.getModelNames();
        double[] prices = vehicle.getModelPrices();

        data.writeInt(names.length);

        for (int i = 0; i < names.length; i++) {
            data.writeUTF(names[i]);
            data.writeDouble(prices[i]);
        }

        data.flush();
    }

    public static Vehicle inputVehicle(InputStream in)
            throws IOException, DuplicateModelNameException {

        DataInputStream data = new DataInputStream(in);

        String className = data.readUTF();
        String brand = data.readUTF();

        Vehicle vehicle = createVehicleByClassName(className, brand);

        int count = data.readInt();

        for (int i = 0; i < count; i++) {
            String name = data.readUTF();
            double price = data.readDouble();

            vehicle.addModel(name, price);
        }

        return vehicle;
    }

    public static void writeVehicle(Vehicle vehicle, Writer out) {

        PrintWriter writer = new PrintWriter(out);

        writer.printf(Locale.US, "%s%n", vehicle.getClass().getName());
        writer.printf(Locale.US, "%s%n", vehicle.getBrand());

        String[] names = vehicle.getModelNames();
        double[] prices = vehicle.getModelPrices();

        writer.printf(Locale.US, "%d%n", names.length);

        for (int i = 0; i < names.length; i++) {
            writer.printf(Locale.US, "%s%n", names[i]);
            writer.printf(Locale.US, "%.2f%n", prices[i]);
        }

        writer.flush();
    }


    public static Vehicle readVehicle(Reader in)
            throws IOException, DuplicateModelNameException {

        Scanner scanner = new Scanner(in);
        scanner.useLocale(Locale.US);

        try {
            String className = scanner.nextLine();
            String brand = scanner.nextLine();
            int count = scanner.nextInt();
            scanner.nextLine();

            Vehicle vehicle = createVehicleByClassName(className, brand);

            for (int i = 0; i < count; i++) {
                String name = scanner.nextLine();
                double price = scanner.nextDouble();
                scanner.nextLine();

                vehicle.addModel(name, price);
            }

            return vehicle;
        } catch (NoSuchElementException e) {
            throw new IOException("Неверный формат текстового файла", e);
        }
    }

    private static Vehicle createVehicleByClassName(String className, String brand)
            throws IOException {

        try {
            Class<?> clazz;

            try {
                clazz = Class.forName(className);
            } catch (ClassNotFoundException e) {

                clazz = Class.forName("com.mycompany.lab3." + className);
            }

            Constructor<?> constructor = clazz.getConstructor(String.class, int.class);

            return (Vehicle) constructor.newInstance(brand, 0);
        } catch (ReflectiveOperationException e) {
            throw new IOException("Не удалось создать объект класса " + className, e);
        }
    }

    public static void serializeVehicle(Vehicle vehicle, String fileName)
            throws IOException {

        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName));

        out.writeObject(vehicle);
        out.close();
    }

    public static Vehicle deserializeVehicle(String fileName)
            throws IOException, ClassNotFoundException {

        ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName));

        Vehicle vehicle = (Vehicle) in.readObject();
        in.close();

        return vehicle;
    }

    public static boolean compareVehicles(Vehicle first, Vehicle second) {

        if (!first.getBrand().equals(second.getBrand())) {
            return false;
        }

        if (first.getSize() != second.getSize()) {
            return false;
        }

        return Arrays.equals(first.getModelNames(), second.getModelNames())
                && Arrays.equals(first.getModelPrices(), second.getModelPrices());
    }
}
