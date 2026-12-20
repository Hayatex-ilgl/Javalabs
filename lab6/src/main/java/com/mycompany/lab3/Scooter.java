package com.mycompany.lab3;

import com.mycompany.lab3.exceptions.DuplicateModelNameException;
import com.mycompany.lab3.exceptions.ModelPriceOutOfBoundsException;
import com.mycompany.lab3.exceptions.NoSuchModelNameException;

import java.util.HashMap;
import java.util.Objects;

public class Scooter implements Vehicle {

    private String _brand;
    private HashMap<String, Double> _models;

    public Scooter() throws DuplicateModelNameException {
        this("Unknown", 2);
    }

    public Scooter(String brand, int size) throws DuplicateModelNameException {
        this._brand = brand;
        this._models = new HashMap<>();

        for (int i = 0; i < size; i++) {
            addModel("Model" + (i + 1), 8000 + i * 1500);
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

    @Override
    public void setModelName(String oldName, String newName)
            throws NoSuchModelNameException, DuplicateModelNameException {

        if (!_models.containsKey(oldName)) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + oldName + " не существует");
        }

        if (oldName.equals(newName)) {
            return;
        }

        if (_models.containsKey(newName)) {
            throw new DuplicateModelNameException(
                    "Модель с названием " + newName + " уже существует");
        }

        Double price = _models.remove(oldName);
        _models.put(newName, price);
    }

    @Override
    public String[] getModelNames() {
        return _models.keySet().toArray(new String[0]);
    }

    @Override
    public double getModelPrice(String name)
            throws NoSuchModelNameException {

        Double price = _models.get(name);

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

        if (!_models.containsKey(name)) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + name + " не существует");
        }

        _models.put(name, price);
    }

    @Override
    public double[] getModelPrices() {
        String[] names = getModelNames();
        double[] prices = new double[names.length];

        for (int i = 0; i < names.length; i++) {
            prices[i] = _models.get(names[i]);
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

        if (_models.containsKey(name)) {
            throw new DuplicateModelNameException(
                    "Модель с названием " + name + " уже существует");
        }

        _models.put(name, price);
    }

    @Override
    public void removeModel(String name)
            throws NoSuchModelNameException {

        if (!_models.containsKey(name)) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + name + " не существует");
        }

        _models.remove(name);
    }

    @Override
    public int getSize() {
        return _models.size();
    }

    @Override
    public String toString() {
        String[] names = getModelNames();
        double[] prices = getModelPrices();

        StringBuilder sb = new StringBuilder("Скутер: ").append(_brand);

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

        return Objects.equals(_brand, other._brand)
                && _models.equals(other._models);
    }

    @Override
    public int hashCode() {
        return Objects.hash(_brand, _models);
    }
}
