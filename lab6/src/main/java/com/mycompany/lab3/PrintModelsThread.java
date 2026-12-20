package com.mycompany.lab3;

public class PrintModelsThread extends Thread {

    private Vehicle vehicle;

    public PrintModelsThread(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    @Override
    public void run() {
        String[] models = vehicle.getModelNames();

        for (String model : models) {
            System.out.println("Модель: " + model);
        }
    }
}
