package com.mycompany.lab3;

import com.mycompany.lab3.exceptions.DuplicateModelNameException;
import com.mycompany.lab3.exceptions.ModelPriceOutOfBoundsException;
import com.mycompany.lab3.exceptions.NoSuchModelNameException;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

public class Motorcycle implements Vehicle, Cloneable {

    private static class Model implements Serializable {
        String _name = null;
        double _price = Double.NaN;

        Model _prev = null;
        Model _next = null;

        Model(String name, double price) {
            this._name = name;
            this._price = price;
        }

        Model() {
        }
    }

    private String _brand;
    private int _size = 0;
    private Model _head;
    private transient long _lastModified;

    {
        _lastModified = System.currentTimeMillis();
    }

    public Motorcycle() throws DuplicateModelNameException {
        this("Unknown", 2);
    }

    public Motorcycle(String brand, int size)
            throws DuplicateModelNameException {

        this._brand = brand;

        _head = new Model();

        _head._next = _head;
        _head._prev = _head;

        for (int i = 0; i < size; i++) {
            addModel("Model" + (i + 1), 14870 + i * 4300);
        }
    }

    @Override
    public String getBrand() {
        return _brand;
    }

    @Override
    public void setBrand(String brand) {
        this._brand = brand;
        _lastModified = System.currentTimeMillis();
    }

    private Model findModel(String name) {

        Model current = _head._next;

        while (current != _head) {

            if (current._name.equals(name)) {
                return current;
            }

            current = current._next;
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

        targetModel._name = newName;
        _lastModified = System.currentTimeMillis();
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

        Model model = findModel(name);

        if (model == null) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + name + " не существует"
            );
        }

        return model._price;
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

        model._price = price;

        _lastModified = System.currentTimeMillis();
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
                    "Цена не может быть отрицательной"
            );
        }

        if (findModel(name) != null) {
            throw new DuplicateModelNameException(
                    "Модель с названием " + name + " уже существует"
            );
        }

        Model newModel = new Model(name, price);

        Model last = _head._prev;

        newModel._next = _head;
        newModel._prev = last;

        last._next = newModel;
        _head._prev = newModel;

        _size++;

        _lastModified = System.currentTimeMillis();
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

        model._prev._next = model._next;
        model._next._prev = model._prev;

        _size--;

        _lastModified = System.currentTimeMillis();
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
        String[] names = getModelNames();
        double[] prices = getModelPrices();

        StringBuffer sb = new StringBuffer();
        sb.append("мотоциклы:").append(_brand).append("\n");

        for (int i = 0; i < getSize(); i++) {
            sb.append("Модель: ").append(names[i])
                    .append(", Цена: ").append(prices[i]).append("\n");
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
    public Motorcycle clone() {
        try {
            Motorcycle copy = (Motorcycle) super.clone();

            copy._head = new Model();
            copy._head._next = copy._head;
            copy._head._prev = copy._head;

            Model current = _head._next;
            Model last = copy._head;

            while (current != _head) {
                Model newModel = new Model(current._name, current._price);

                newModel._prev = last;
                newModel._next = copy._head;

                last._next = newModel;
                copy._head._prev = newModel;

                last = newModel;
                current = current._next;
            }

            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
