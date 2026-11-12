package com.mycompany.lab4;

import java.io.Serializable;

public class Motorcycle implements Vehicle {

    private static class Model implements Serializable {
        String _name = null;
        double _price = Double.NaN;
        Model _prev = null;
        Model _next = null;

        Model(String name, double price) {
            _name = name;
            _price = price;
        }

        Model() {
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

    private String _brand;
    private int _size = 0;
    private Model _head;
    private transient long _lastModified;

    {
        _lastModified = System.currentTimeMillis();
    }

    public Motorcycle(String brand, int size)
            throws DuplicateModelNameException {

        _brand = brand;
        _size = size;
        _head = new Model();

        _head._next = _head;
        _head._prev = _head;

        for (int i = 0; i < size; i++) {
            addModelInternal("Model" + (i + 1), 14870 + i * 4300);
        }

        updateLastModified();
    }

    @Override
    public String getBrand() {
        return _brand;
    }

    @Override
    public void setBrand(String brand) {
        _brand = brand;
        updateLastModified();
    }

    private void updateLastModified() {
        _lastModified = System.currentTimeMillis();
    }

    private void addModelInternal(String name, double price) {
        Model newModel = new Model(name, price);

        newModel._next = _head;
        newModel._prev = _head._prev;

        _head._prev._next = newModel;
        _head._prev = newModel;
    }

    private boolean isModelExist(String name) {
        Model current = _head._next;

        while (current != _head) {
            if (name.equals(current._name)) {
                return true;
            }
            current = current._next;
        }
        return false;
    }

    @Override
    public void setModelName(String oldName, String newName)
            throws NoSuchModelNameException, DuplicateModelNameException {

        if (oldName.equals(newName)) {
            return;
        }

        Model targetNode = null;
        Model current = _head._next;

        while (current != _head) {

            if (newName.equals(current._name)) {
                throw new DuplicateModelNameException(
                        "Модель с названием " + newName + " уже существует");
            }

            if (oldName.equals(current._name)) {
                targetNode = current;
            }

            current = current._next;
        }

        if (targetNode == null) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + oldName + " не существует");
        }

        targetNode._name = newName;
        updateLastModified();
    }

    @Override
    public String[] getModelNames() {

        String[] names = new String[_size];
        Model current = _head._next;

        for (int i = 0; i < _size; i++) {
            names[i] = current._name;
            current = current._next;
        }

        return names;
    }

    @Override
    public double getModelPrice(String name)
            throws NoSuchModelNameException {

        Model current = _head._next;

        while (current != _head) {
            if (name.equals(current._name)) {
                return current._price;
            }
            current = current._next;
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

        Model current = _head._next;

        while (current != _head) {
            if (name.equals(current._name)) {
                current._price = price;
                updateLastModified();
                return;
            }
            current = current._next;
        }

        throw new NoSuchModelNameException(
                "Модель с названием " + name + " не существует");
    }

    @Override
    public double[] getModelPrices() {

        double[] prices = new double[_size];
        Model current = _head._next;

        for (int i = 0; i < _size; i++) {
            prices[i] = current._price;
            current = current._next;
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

        if (isModelExist(name)) {
            throw new DuplicateModelNameException(
                    "Модель с названием " + name + " уже существует");
        }

        addModelInternal(name, price);
        _size++;
        updateLastModified();
    }

    @Override
    public void removeModel(String name)
            throws NoSuchModelNameException {

        Model current = _head._next;

        while (current != _head) {

            if (name.equals(current._name)) {
                current._prev._next = current._next;
                current._next._prev = current._prev;

                _size--;
                updateLastModified();
                return;
            }

            current = current._next;
        }

        throw new NoSuchModelNameException(
                "Модель с названием " + name + " не существует");
    }

    @Override
    public int getSize() {
        return _size;
    }

    public long getLastModified() {
        return _lastModified;
    }

    @Override
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("Motorcycle{mark='").append(_brand).append("', lastModified=").append(_lastModified).append(", size=").append(_size).append(", models=[");

        Model current = _head._next;

        while (current != _head) {

            if (current._prev != _head) {
                sb.append(", ");
            }

            sb.append("{name='").append(current.getName()).append("', price=").append(current.getPrice()).append("}");
            current = current._next;
        }

        sb.append("]}");

        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Motorcycle)) {
            return false;
        }

        Motorcycle other = (Motorcycle) obj;

        if (!_brand.equals(other._brand)) {
            return false;
        }

        if (_size != other._size) {
            return false;
        }

        Model current = _head._next;
        Model otherCurrent = other._head._next;

        while (current != _head) {

            if (!current._name.equals(otherCurrent._name)) {
                return false;
            }

            if (Double.compare(current._price, otherCurrent._price) != 0) {
                return false;
            }

            current = current._next;
            otherCurrent = otherCurrent._next;
        }

        return true;
    }

    @Override
    public int hashCode() {

        int result = _brand.hashCode();
        Model current = _head._next;

        while (current != _head) {

            result = 31 * result + current._name.hashCode();
            result = 31 * result + Double.hashCode(current._price);

            current = current._next;
        }

        return result;
    }

    @Override
    public Motorcycle clone() {

        try {
            Motorcycle copy = (Motorcycle) super.clone();

            copy._head = new Model();
            copy._head._prev = copy._head;
            copy._head._next = copy._head;

            Model current = _head._next;

            while (current != _head) {
                copy.addModelInternal(current._name, current._price);
                current = current._next;
            }

            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}