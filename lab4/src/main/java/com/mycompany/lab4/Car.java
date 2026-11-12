package com.mycompany.lab4;

import java.io.Serializable;
import java.util.Arrays;

public class Car implements Vehicle {

    private String _brand;
    private Model[] _models;

    public Car(String brand, int size)
            throws DuplicateModelNameException {

        _brand = brand;
        _models = new Model[size];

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
        _brand = brand;
    }

    private static class Model implements Serializable {

        private String _name;
        private double _price;

        public Model(String name, double price) {
            _name = name;
            _price = price;
        }

        public String getName() {
            return _name;
        }

        public void setName(String name) {
            _name = name;
        }

        public double getPrice() {
            return _price;
        }

        public void setPrice(double price) {
            _price = price;
        }
    }

    private boolean isModelExist(String name) {
        for (Model model : _models) {
            if (model.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void setModelName(String oldName, String newName)
            throws NoSuchModelNameException, DuplicateModelNameException {

        if (oldName.equals(newName)) {
            return;
        }

        Model targetModel = null;

        for (Model model : _models) {

            if (model.getName().equals(newName)) {
                throw new DuplicateModelNameException(
                        "Модель с названием " + newName + " уже существует");
            }

            if (model.getName().equals(oldName)) {
                targetModel = model;
            }
        }

        if (targetModel == null) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + oldName + " не существует");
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

        for (Model model : _models) {
            if (model.getName().equals(name)) {
                return model.getPrice();
            }
        }

        throw new NoSuchModelNameException(
                "Модель с названием " + name + " не существует");
    }

    @Override
    public void setModelPrice(String name, double price)
            throws NoSuchModelNameException {

        if (price < 0) {
            throw new ModelPriceOutOfBoundsException(
                    "Цена не может быть отрицательной");
        }

        for (Model model : _models) {
            if (model.getName().equals(name)) {
                model.setPrice(price);
                return;
            }
        }

        throw new NoSuchModelNameException(
                "Модель с названием " + name + " не существует");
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
                    "Цена модели не может быть отрицательной");
        }

        if (isModelExist(name)) {
            throw new DuplicateModelNameException(
                    "Модель с названием " + name + " уже существует");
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
            throw new NoSuchModelNameException(
                    "Модель с названием " + name + " не существует");
        }

        if (index < _models.length - 1) {
            System.arraycopy(_models, index + 1, _models, index, _models.length - (index + 1));
        }

        _models = Arrays.copyOf(_models, _models.length - 1);
    }

    @Override
    public int getSize() {
        return _models.length;
    }

    @Override
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("Car{mark='").append(_brand).append("', size=").append(_models.length).append(", models=[");

        for (int i = 0; i < _models.length; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            sb.append("{name='").append(_models[i].getName()).append("', price=").append(_models[i].getPrice()).append("}");
        }
        sb.append("]}");

        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Car)) {
            return false;
        }

        Car other = (Car) obj;

        if (!_brand.equals(other._brand)) {
            return false;
        }

        if (_models.length != other._models.length) {
            return false;
        }

        for (int i = 0; i < _models.length; i++) {

            if (!_models[i].getName().equals(other._models[i].getName())) {
                return false;
            }

            if (Double.compare(_models[i].getPrice(), other._models[i].getPrice()) != 0) {
                return false;
            }
        }

        return true;
    }

    @Override
    public int hashCode() {

        int result = _brand.hashCode();

        for (Model model : _models) {
            result = 31 * result + model.getName().hashCode();
            result = 31 * result + Double.hashCode(model.getPrice());
        }

        return result;
    }

    @Override
    public Car clone() {

        try {
            Car copy = (Car) super.clone();

            copy._models = new Model[_models.length];

            for (int i = 0; i < _models.length; i++) {
                copy._models[i] = new Model(_models[i].getName(), _models[i].getPrice());
            }

            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}