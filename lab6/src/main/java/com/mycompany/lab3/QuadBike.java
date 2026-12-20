package com.mycompany.lab3;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;

public class QuadBike implements Vehicle {

    private static class Model implements Serializable {

        private String name;
        private double price;

        Model(String name, double price) {
            this.name = name;
            this.price = price;
        }

        String getName() {
            return name;
        }

        double getPrice() {
            return price;
        }

        void setName(String name) {
            this.name = name;
        }

        void setPrice(double price) {
            this.price = price;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Model)) {
                return false;
            }

            Model other = (Model) obj;

            return Double.compare(price, other.price) == 0
                    && Objects.equals(name, other.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, price);
        }
    }

    private String brand;
    private ArrayList<Model> models;

    public QuadBike() throws DuplicateModelNameException {
        this("Unknown", 2);
    }

    public QuadBike(String brand, int size)
            throws DuplicateModelNameException {

        this.brand = brand;
        this.models = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            addModel("Model" + (i + 1), 25000 + i * 5000);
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

    private Model findModel(String name) {
        for (Model model : models) {
            if (model.getName().equals(name)) {
                return model;
            }
        }
        return null;
    }

    @Override
    public void setModelName(String oldName, String newName)
            throws NoSuchModelNameException, DuplicateModelNameException {

        Model target = findModel(oldName);

        if (target == null) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + oldName + " не существует");
        }

        if (oldName.equals(newName)) {
            return;
        }

        if (findModel(newName) != null) {
            throw new DuplicateModelNameException(
                    "Модель с названием " + newName + " уже существует");
        }

        target.setName(newName);
    }

    @Override
    public String[] getModelNames() {
        String[] names = new String[models.size()];

        for (int i = 0; i < models.size(); i++) {
            names[i] = models.get(i).getName();
        }

        return names;
    }

    @Override
    public double getModelPrice(String name)
            throws NoSuchModelNameException {

        Model model = findModel(name);

        if (model == null) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + name + " не существует");
        }

        return model.getPrice();
    }

    @Override
    public void setModelPrice(String name, double price)
            throws NoSuchModelNameException {

        if (price < 0) {
            throw new ModelPriceOutOfBoundsException(
                    "Цена не может быть отрицательной");
        }

        Model model = findModel(name);

        if (model == null) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + name + " не существует");
        }

        model.setPrice(price);
    }

    @Override
    public double[] getModelPrices() {
        double[] prices = new double[models.size()];

        for (int i = 0; i < models.size(); i++) {
            prices[i] = models.get(i).getPrice();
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

        if (findModel(name) != null) {
            throw new DuplicateModelNameException(
                    "Модель с названием " + name + " уже существует");
        }

        models.add(new Model(name, price));
    }

    @Override
    public void removeModel(String name)
            throws NoSuchModelNameException {

        Model model = findModel(name);

        if (model == null) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + name + " не существует");
        }

        models.remove(model);
    }

    @Override
    public int getSize() {
        return models.size();
    }

    @Override
    public String toString() {
        String[] names = getModelNames();
        double[] prices = getModelPrices();

        StringBuilder sb = new StringBuilder("Квадроцикл: ").append(brand);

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
        if (!(obj instanceof QuadBike)) {
            return false;
        }

        QuadBike other = (QuadBike) obj;

        return Objects.equals(brand, other.brand)
                && models.equals(other.models);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, models);
    }
}
