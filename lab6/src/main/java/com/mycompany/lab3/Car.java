package com.mycompany.lab3;

import com.mycompany.lab3.exceptions.DuplicateModelNameException;
import com.mycompany.lab3.exceptions.ModelPriceOutOfBoundsException;
import com.mycompany.lab3.exceptions.NoSuchModelNameException;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

public class Car implements Vehicle, Cloneable {

    private String _brand;
    private Model[] _models;

    public Car() throws DuplicateModelNameException {
        this("Unknown", 2);
    }

    public Car(String brand, int size)
            throws DuplicateModelNameException {

        this._brand = brand;
        this._models = new Model[size];

        for (int i = 0; i < size; i++) {
            String name = "Model" + (i + 1);
            double price = 15000 + i * 3000;

            _models[i] = new Model(name, price);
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

    private static class Model implements Serializable {

        private String _name;
        private double _price;

        public Model(String name, double price) {
            this._name = name;
            this._price = price;
        }

        public String getName() {
            return _name;
        }

        public void setName(String name) {
            this._name = name;
        }

        public double getPrice() {
            return _price;
        }

        public void setPrice(double price) {
            this._price = price;
        }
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

        Model targetModel = findModel(oldName);

        if (targetModel == null) {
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

        targetModel.setName(newName);
    }

    @Override
    public String[] getModelNames() {

        String[] names = new String[_models.length];

        for (int i = 0; i < _models.length; i++) {
            names[i] = _models[i].getName();
        }

        return names;
    }

    @Override
    public double getModelPrice(String name)
            throws NoSuchModelNameException {

        Model model = findModel(name);

        if (model == null) {
            throw new NoSuchModelNameException(
                    "Модель " + name + " не существует"
            );
        }

        return model.getPrice();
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

        model.setPrice(price);
    }

    @Override
    public double[] getModelPrices() {

        double[] prices = new double[_models.length];

        for (int i = 0; i < _models.length; i++) {
            prices[i] = _models[i].getPrice();
        }

        return prices;
    }

    @Override
    public void addModel(String name, double price)
            throws DuplicateModelNameException {

        if (price < 0) {
            throw new ModelPriceOutOfBoundsException(
                    "Цена модели не может быть отрицательной"
            );
        }

        if (findModel(name) != null) {
            throw new DuplicateModelNameException(
                    "Модель с названием " + name + " уже существует"
            );
        }

        _models = Arrays.copyOf(_models, _models.length + 1);

        _models[_models.length - 1] = new Model(name, price);
    }

    @Override
    public void removeModel(String name)
            throws NoSuchModelNameException {

        int index = -1;

        for (int i = 0; i < _models.length; i++) {

            if (_models[i].getName().equals(name)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            throw new NoSuchModelNameException("Модель с названием " + name + " не существует");
        }

        Model[] newModels = Arrays.copyOf(_models, _models.length - 1);
        if (index < _models.length - 1) {

            System.arraycopy(
                    _models,
                    index + 1,
                    newModels,
                    index,
                    _models.length - index - 1
            );
        }

        _models = newModels;
    }

    @Override
    public int getSize() {
        return _models.length;
    }

    @Override
    public String toString() {
        String[] names = getModelNames();
        double[] prices = getModelPrices();

        StringBuffer sb = new StringBuffer();
        sb.append("Автомобиль: ").append(_brand)
                .append("\nКоличество моделей: ").append(getSize());

        for (int i = 0; i < getSize(); i++) {
            sb.append("\nМодель: ").append(names[i])
                    .append(", Цена: ").append(prices[i]);
        }

        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Vehicle)) {
            return false;
        }

        Vehicle other = (Vehicle) obj;
        return Objects.equals(getBrand(), other.getBrand())
                && Arrays.equals(getModelNames(), other.getModelNames())
                && Arrays.equals(getModelPrices(), other.getModelPrices());
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(getBrand());
        result = 31 * result + Arrays.hashCode(getModelNames());
        result = 31 * result + Arrays.hashCode(getModelPrices());
        return result;
    }

    @Override
    public Car clone() {
        try {
            Car copy = (Car) super.clone();

            copy._models = new Model[_models.length];

            for (int i = 0; i < _models.length; i++) {
                copy._models[i] = new Model(
                        _models[i].getName(),
                        _models[i].getPrice()
                );
            }

            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
