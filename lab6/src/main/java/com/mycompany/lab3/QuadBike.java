package com.mycompany.lab3;

import com.mycompany.lab3.exceptions.DuplicateModelNameException;
import com.mycompany.lab3.exceptions.ModelPriceOutOfBoundsException;
import com.mycompany.lab3.exceptions.NoSuchModelNameException;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;

public class QuadBike implements Vehicle {

    private static class Model implements Serializable {

        private String _name;
        private double _price;

        Model(String name, double price) {
            this._name = name;
            this._price = price;
        }

        String getName() {
            return _name;
        }

        double getPrice() {
            return _price;
        }

        void setName(String name) {
            this._name = name;
        }

        void setPrice(double price) {
            this._price = price;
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

            return Double.compare(_price, other._price) == 0
                    && Objects.equals(_name, other._name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(_name, _price);
        }
    }

    private String _brand;
    private ArrayList<Model> _models;

    public QuadBike() throws DuplicateModelNameException {
        this("Unknown", 2);
    }

    public QuadBike(String brand, int size)
            throws DuplicateModelNameException {

        this._brand = brand;
        this._models = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            addModel("Model" + (i + 1), 25000 + i * 5000);
        }
    }

    @Override
    public String getBrand() {
        return _brand;
    }

    @Override
    public void setBrand(String brand) {
        this._brand = brand;
    }

    private Model findModel(String name) {
        for (Model model : _models) {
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
        String[] names = new String[_models.size()];

        for (int i = 0; i < _models.size(); i++) {
            names[i] = _models.get(i).getName();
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
        double[] prices = new double[_models.size()];

        for (int i = 0; i < _models.size(); i++) {
            prices[i] = _models.get(i).getPrice();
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

        _models.add(new Model(name, price));
    }

    @Override
    public void removeModel(String name)
            throws NoSuchModelNameException {

        Model model = findModel(name);

        if (model == null) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + name + " не существует");
        }

        _models.remove(model);
    }

    @Override
    public int getSize() {
        return _models.size();
    }

    @Override
    public String toString() {
        String[] names = getModelNames();
        double[] prices = getModelPrices();

        StringBuilder sb = new StringBuilder("Квадроцикл: ").append(_brand);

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

        return Objects.equals(_brand, other._brand)
                && _models.equals(other._models);
    }

    @Override
    public int hashCode() {
        return Objects.hash(_brand, _models);
    }
}
