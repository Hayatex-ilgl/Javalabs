package com.mycompany.lab4;

import java.io.BufferedReader;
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
import java.util.Arrays;
import java.util.Objects;

public class VehicleUtils {

    public static double getAveragePrice(Vehicle vehicle) {

        if (vehicle.getSize() == 0) {
            return 0;
        }

        double[] prices = vehicle.getModelPrices();

        double sum = 0;

        for (double price : prices) {
            sum += price;
        }

        return sum / prices.length;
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

    public static void outputVehicle(Vehicle vehicle, OutputStream out) throws IOException {

        DataOutputStream data = new DataOutputStream(out);

        if (vehicle instanceof Car) {
            data.writeInt(0);
        } else {
            data.writeInt(1);
        }

        byte[] brandBytes = vehicle.getBrand().getBytes();

        data.writeInt(brandBytes.length);
        data.write(brandBytes);

        String[] names = vehicle.getModelNames();
        double[] prices = vehicle.getModelPrices();

        data.writeInt(names.length);

        for (int i = 0; i < names.length; i++) {
            byte[] nameBytes = names[i].getBytes();

            data.writeInt(nameBytes.length);
            data.write(nameBytes);
            data.writeDouble(prices[i]);
        }

        data.flush();
    }

    public static Vehicle inputVehicle(InputStream in)
            throws IOException, DuplicateModelNameException {

        DataInputStream data = new DataInputStream(in);

        int type = data.readInt();
        Vehicle vehicle;

        if (type == 0) {
            vehicle = new Car(null, 0);
        } else {
            vehicle = new Motorcycle(null, 0);
        }

        byte[] brandBytes = new byte[data.readInt()];
        data.readFully(brandBytes);

        vehicle.setBrand(new String(brandBytes));

        int count = data.readInt();

        for (int i = 0; i < count; i++) {
            byte[] nameBytes = new byte[data.readInt()];
            data.readFully(nameBytes);

            double price = data.readDouble();

            vehicle.addModel(new String(nameBytes), price);
        }

        return vehicle;
    }

    public static void writeVehicle(Vehicle vehicle, Writer out) {

        PrintWriter writer = new PrintWriter(out);

        // первым делом записываем тип транспортного средства,
        // чтобы при чтении его не надо было вводить отдельно
        writer.println(vehicle.getClass().getSimpleName());

        writer.println(vehicle.getBrand());

        String[] names = vehicle.getModelNames();
        double[] prices = vehicle.getModelPrices();

        writer.println(names.length);

        for (int i = 0; i < names.length; i++) {
            writer.println(names[i]);
            writer.println(prices[i]);
        }

        writer.flush();
    }

    public static Vehicle readVehicle(Reader in)
            throws IOException, DuplicateModelNameException {

        BufferedReader reader = new BufferedReader(in);

        String type = reader.readLine();
        Vehicle vehicle;

        if ("Car".equals(type)) {
            vehicle = new Car(null, 0);
        } else if ("Motorcycle".equals(type)) {
            vehicle = new Motorcycle(null, 0);
        } else {
            throw new IOException("Неизвестный тип транспортного средства: " + type);
        }

        vehicle.setBrand(reader.readLine());

        int count = Integer.parseInt(reader.readLine());

        for (int i = 0; i < count; i++) {
            String name = reader.readLine();
            double price = Double.parseDouble(reader.readLine());

            vehicle.addModel(name, price);
        }

        return vehicle;
    }

    // запись объекта в файл целиком: ObjectOutputStream сам сохраняет
    // и данные, и класс объекта, поэтому при чтении ничего вводить не нужно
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

    // общая проверка равенства: марка, названия моделей, цены
    // (нужна boolean equals(Object) в Car и Motorcycle)
    public static boolean vehiclesEqual(Vehicle first, Vehicle second) {

        if (!Objects.equals(first.getBrand(), second.getBrand())) {
            return false;
        }

        return Arrays.equals(first.getModelNames(), second.getModelNames())
                && Arrays.equals(first.getModelPrices(), second.getModelPrices());
    }

    // общий хэш-код, считается из тех же данных, что и vehiclesEqual
    public static int vehicleHashCode(Vehicle vehicle) {

        int result = Objects.hashCode(vehicle.getBrand());

        String[] names = vehicle.getModelNames();
        double[] prices = vehicle.getModelPrices();

        for (int i = 0; i < names.length; i++) {

            result = 31 * result + names[i].hashCode();

            long priceBits = Double.doubleToLongBits(prices[i]);
            result = 31 * result + (int) (priceBits ^ (priceBits >>> 32));
        }

        return result;
    }

    // общая сборка строки для toString через StringBuffer
    public static String vehicleToString(Vehicle vehicle, String title) {

        StringBuffer buffer = new StringBuffer();

        buffer.append(title).append(" \"").append(vehicle.getBrand()).append("\"");
        buffer.append(", моделей: ").append(vehicle.getSize()).append("\n");

        String[] names = vehicle.getModelNames();
        double[] prices = vehicle.getModelPrices();

        for (int i = 0; i < names.length; i++) {
            buffer.append("Модель: ").append(names[i]);
            buffer.append(", цена: ").append(prices[i]).append("\n");
        }

        return buffer.toString();
    }
}