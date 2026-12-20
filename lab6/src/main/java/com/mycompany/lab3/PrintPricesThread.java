package com.mycompany.lab3;

public class PrintPricesThread extends Thread {

    private Vehicle vehicle;

    public PrintPricesThread(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    @Override
    public void run() {
        double[] prices = vehicle.getModelPrices();

        for (double price : prices) {
            System.out.println("Цена модели: " + price);
        }
    }
}
