package com.mycompany.lab3;

import com.mycompany.lab3.exceptions.DuplicateModelNameException;
import com.mycompany.lab3.exceptions.NoSuchModelNameException;

import java.io.Serializable;

public interface Vehicle extends Serializable{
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
}
