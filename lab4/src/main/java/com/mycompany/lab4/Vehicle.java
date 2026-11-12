package com.mycompany.lab4;

import java.io.Serializable;

public interface Vehicle extends Serializable, Cloneable {
    String getBrand();

    void setBrand(String brand);

    void setModelName(String oldName, String newName)
            throws NoSuchModelNameException, DuplicateModelNameException;

    String[] getModelNames();

    double getModelPrice(String name)
            throws NoSuchModelNameException;

    void setModelPrice(String name, double price)
            throws NoSuchModelNameException;

    double[] getModelPrices();

    void addModel(String name, double price)
            throws DuplicateModelNameException;

    void removeModel(String name)
            throws NoSuchModelNameException;

    int getSize();

    String toString();

    boolean equals(Object obj);

    int hashCode();

    Object clone();
}