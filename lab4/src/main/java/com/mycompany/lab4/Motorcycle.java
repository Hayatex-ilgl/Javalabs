package com.mycompany.lab4;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

public class Motorcycle implements Vehicle, Cloneable {

    // static, чтобы модель не хранила ссылку на внешний объект:
    // тогда клонирование и сериализация не тянут лишнее
    private static class Model implements Serializable {
        String name = null;
        double price = Double.NaN;

        Model prev = null;
        Model next = null;

        Model(String name, double price) {
            this.name = name;
            this.price = price;
        }

        Model() {
        }
    }

    private String brand;
    private int size = 0;
    private Model head;
    private transient long lastModified;

    {
        lastModified = System.currentTimeMillis();
    }

    public Motorcycle(String brand, int size)
            throws DuplicateModelNameException {

        this.brand = brand;

        head = new Model();

        head.next = head;
        head.prev = head;

        for (int i = 0; i < size; i++) {
            addModel("Model" + (i + 1), 14870 + i * 4300);
        }
    }

    @Override
    public String getBrand() {
        return brand;
    }

    @Override
    public void setBrand(String brand) {
        this.brand = brand;
        lastModified = System.currentTimeMillis();
    }

    private Model findModel(String name) {

        Model current = head.next;

        while (current != head) {

            if (current.name.equals(name)) {
                return current;
            }

            current = current.next;
        }

        return null;
    }


    @Override
    public void setModelName(String oldName, String newName)
        throws NoSuchModelNameException, DuplicateModelNameException {

    Model targetModel = null;
    Model current = head.next;

    while (current != head) {

        if (current.name.equals(oldName)) {
            targetModel = current;
        }

        if (current.name.equals(newName)) {
            throw new DuplicateModelNameException(
                    "Модель с названием " + newName + " уже существует");
        }

        current = current.next;
    }

    if (targetModel == null) {
        throw new NoSuchModelNameException(
                    "Модель с названием " + oldName + " не существует");
    }

    targetModel.name = newName;
}
    
    @Override
    public String[] getModelNames() {

        String[] names = new String[size];

        Model current = head.next;

        for (int i = 0; i < size; i++) {
            names[i] = current.name;
            current = current.next;
        }

        return names;
    }

    @Override
    public double getModelPrice(String name)
            throws NoSuchModelNameException {

        Model model = findModel(name);

        if (model == null) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + name + " не существует"
            );
        }

        return model.price;
    }

    @Override
    public void setModelPrice(String name, double price)
            throws NoSuchModelNameException {

        if (price < 0) {
            throw new ModelPriceOutOfBoundsException(
                    "Цена не может быть отрицательной"
            );
        }

        Model model = findModel(name);

        if (model == null) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + name + " не существует"
            );
        }

        model.price = price;

        lastModified = System.currentTimeMillis();
    }

    @Override
    public double[] getModelPrices() {

        double[] prices = new double[size];

        Model current = head.next;

        for (int i = 0; i < size; i++) {
            prices[i] = current.price;
            current = current.next;
        }

        return prices;
    }

    @Override
    public void addModel(String name, double price)
            throws DuplicateModelNameException {

        if (price < 0) {
            throw new ModelPriceOutOfBoundsException(
                    "Цена не может быть отрицательной"
            );
        }

        if (findModel(name) != null) {
            throw new DuplicateModelNameException(
                    "Модель с названием " + name + " уже существует"
            );
        }

        Model newModel = new Model(name, price);

        Model last = head.prev;

        newModel.next = head;
        newModel.prev = last;

        last.next = newModel;
        head.prev = newModel;

        size++;

        lastModified = System.currentTimeMillis();
    }

    @Override
    public void removeModel(String name)
            throws NoSuchModelNameException {

        Model model = findModel(name);

        if (model == null) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + name + " не существует"
            );
        }

        model.prev.next = model.next;
        model.next.prev = model.prev;

        size--;

        lastModified = System.currentTimeMillis();
    }
    
    @Override
    public int getSize() {
        return size;
    }

    public long getLastModified() {
        return lastModified;
    }

    // ==== методы из лабораторной работы №4 ====

    @Override
    public String toString() {

        StringBuffer buffer = new StringBuffer();

        buffer.append("Мотоцикл \"").append(brand).append("\"");
        buffer.append(", моделей: ").append(size).append("\n");

        Model current = head.next;

        while (current != head) {
            buffer.append("Модель: ").append(current.name);
            buffer.append(", цена: ").append(current.price).append("\n");
            current = current.next;
        }

        return buffer.toString();
    }

    @Override
    public boolean equals(Object obj) {

        if (!(obj instanceof Vehicle)) {
            return false;
        }

        Vehicle other = (Vehicle) obj;

        if (!Objects.equals(brand, other.getBrand())) {
            return false;
        }

        return Arrays.equals(getModelNames(), other.getModelNames())
                && Arrays.equals(getModelPrices(), other.getModelPrices());
    }

    @Override
    public int hashCode() {

        int result = Objects.hashCode(brand);

        String[] names = getModelNames();
        double[] prices = getModelPrices();

        for (int i = 0; i < names.length; i++) {

            result = 31 * result + names[i].hashCode();

            long priceBits = Double.doubleToLongBits(prices[i]);
            result = 31 * result + (int) (priceBits ^ (priceBits >>> 32));
        }

        return result;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {

        Motorcycle copy = (Motorcycle) super.clone();

        // список строим заново, чтобы у клона были свои узлы,
        // а не узлы оригинала
        copy.head = new Model();

        copy.head.next = copy.head;
        copy.head.prev = copy.head;

        Model current = head.next;

        while (current != head) {

            Model copyModel = new Model(current.name, current.price);

            copyModel.prev = copy.head.prev;
            copyModel.next = copy.head;

            copy.head.prev.next = copyModel;
            copy.head.prev = copyModel;

            current = current.next;
        }

        copy.lastModified = System.currentTimeMillis();

        return copy;
    }
}