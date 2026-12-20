package com.mycompany.lab3;

import java.util.HashMap;
import java.util.Objects;

public class Scooter implements Vehicle {

    private String brand;
    private HashMap<String, Double> models;

    public Scooter() throws DuplicateModelNameException {
        this("Unknown", 2);
    }

    public Scooter(String brand, int size) throws DuplicateModelNameException {
        this.brand = brand;
        this.models = new HashMap<>();

        for (int i = 0; i < size; i++) {
            addModel("Model" + (i + 1), 8000 + i * 1500);
        }
    }

    @Override
    public String getBrand() {
        return brand;
    }

    @Override
    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    public void setModelName(String oldName, String newName)
            throws NoSuchModelNameException, DuplicateModelNameException {

        if (!models.containsKey(oldName)) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + oldName + " не существует");
        }

        if (oldName.equals(newName)) {
            return;
        }

        if (models.containsKey(newName)) {
            throw new DuplicateModelNameException(
                    "Модель с названием " + newName + " уже существует");
        }

        Double price = models.remove(oldName);
        models.put(newName, price);
    }

    @Override
    public String[] getModelNames() {
        return models.keySet().toArray(new String[0]);
    }

    @Override
    public double getModelPrice(String name)
            throws NoSuchModelNameException {

        Double price = models.get(name);

        if (price == null) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + name + " не существует");
        }

        return price;
    }

    @Override
    public void setModelPrice(String name, double price)
            throws NoSuchModelNameException {

        if (price < 0) {
            throw new ModelPriceOutOfBoundsException(
                    "Цена не может быть отрицательной");
        }

        if (!models.containsKey(name)) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + name + " не существует");
        }

        models.put(name, price);
    }

    @Override
    public double[] getModelPrices() {
        String[] names = getModelNames();
        double[] prices = new double[names.length];

        for (int i = 0; i < names.length; i++) {
            prices[i] = models.get(names[i]);
        }

        return prices;
    }

    @Override
    public void addModel(String name, double price)
            throws DuplicateModelNameException {

        if (price < 0) {
            throw new ModelPriceOutOfBoundsException(
                    "Цена не может быть отрицательной");
        }

        if (models.containsKey(name)) {
            throw new DuplicateModelNameException(
                    "Модель с названием " + name + " уже существует");
        }

        models.put(name, price);
    }

    @Override
    public void removeModel(String name)
            throws NoSuchModelNameException {

        if (!models.containsKey(name)) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + name + " не существует");
        }

        models.remove(name);
    }

    @Override
    public int getSize() {
        return models.size();
    }

    @Override
    public String toString() {
        String[] names = getModelNames();
        double[] prices = getModelPrices();

        StringBuilder sb = new StringBuilder("Скутер: ").append(brand);

        for (int i = 0; i < names.length; i++) {
            sb.append("\nМодель: ").append(names[i])
              .append(", цена: ").append(prices[i]);
        }

        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scooter)) {
            return false;
        }

        Scooter other = (Scooter) obj;

        return Objects.equals(brand, other.brand)
                && models.equals(other.models);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, models);
    }
}
