package com.mycompany.lab3.threads;

import com.mycompany.lab3.Vehicle;

public class PrintModelsThread extends Thread {

    private final Vehicle _vehicle;

    public PrintModelsThread(Vehicle vehicle) {
        _vehicle = vehicle;
    }

    @Override
    public void run() {
        String[] models = _vehicle.getModelNames();

        for (String model : models) {
            System.out.println("Модель: " + model);
        }
    }
}
