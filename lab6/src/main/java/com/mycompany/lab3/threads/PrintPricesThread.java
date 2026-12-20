package com.mycompany.lab3.threads;

import com.mycompany.lab3.Vehicle;

public class PrintPricesThread extends Thread {

    private final Vehicle _vehicle;

    public PrintPricesThread(Vehicle vehicle) {
        _vehicle = vehicle;
    }

    @Override
    public void run() {
        double[] prices = _vehicle.getModelPrices();

        for (double price : prices) {
            System.out.println("Цена модели: " + price);
        }
    }
}
