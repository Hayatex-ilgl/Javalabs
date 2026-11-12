package com.mycompany.lab4;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

public abstract class Vehicle implements Serializable {

    public abstract String getBrand();

    public abstract void setBrand(String brand);

    public abstract void setModelName(String oldName, String newName)
            throws NoSuchModelNameException, DuplicateModelNameException;

    public abstract String[] getModelNames();

    public abstract double getModelPrice(String name)
            throws NoSuchModelNameException;

    public abstract void setModelPrice(String name, double price)
            throws NoSuchModelNameException;

    public abstract double[] getModelPrices();

    public abstract void addModel(String name, double price)
            throws DuplicateModelNameException;

    public abstract void removeModel(String name)
            throws NoSuchModelNameException;

    public abstract int getSize();

    public abstract String getTitle();

    @Override
    public boolean equals(Object obj) {

        if (!(obj instanceof Vehicle)) {
            return false;
        }

        Vehicle other = (Vehicle) obj;

        if (!Objects.equals(getBrand(), other.getBrand())) {
            return false;
        }

        return Arrays.equals(getModelNames(), other.getModelNames())
                && Arrays.equals(getModelPrices(), other.getModelPrices());
    }

    @Override
    public int hashCode() {

        int result = Objects.hashCode(getBrand());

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
    public String toString() {

        StringBuffer buffer = new StringBuffer();

        buffer.append(getTitle()).append(" \"").append(getBrand()).append("\"");
        buffer.append(", моделей: ").append(getSize()).append("\n");

        String[] names = getModelNames();
        double[] prices = getModelPrices();

        for (int i = 0; i < names.length; i++) {
            buffer.append("Модель: ").append(names[i]);
            buffer.append(", цена: ").append(prices[i]).append("\n");
        }

        return buffer.toString();
    }
}