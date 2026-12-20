package com.mycompany.lab3.threads;

import com.mycompany.lab3.Vehicle;

public class PrintBrandRunnable implements Runnable {

    private final Vehicle _vehicle;
    private final long _workMillis;

    public PrintBrandRunnable(Vehicle vehicle, long workMillis) {
        _vehicle = vehicle;
        _workMillis = workMillis;
    }

    @Override
    public void run() {
        String thread = Thread.currentThread().getName();
        System.out.println(thread + " начал: " + _vehicle.getBrand());

        try {
            Thread.sleep(_workMillis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println(thread + " закончил: " + _vehicle.getBrand());
    }
}
