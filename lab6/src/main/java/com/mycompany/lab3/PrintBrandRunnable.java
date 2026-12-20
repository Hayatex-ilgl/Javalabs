package com.mycompany.lab3;

public class PrintBrandRunnable implements Runnable {

    private Vehicle vehicle;

    public PrintBrandRunnable(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    @Override
    public void run() {
        System.out.println("Марка транспортного средства: " + vehicle.getBrand());
    }
}
