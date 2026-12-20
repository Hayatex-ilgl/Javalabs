package com.mycompany.lab3;

import java.util.concurrent.locks.ReentrantLock;

public class PrintAllPricesRunnable implements Runnable {

    private Vehicle vehicle;
    private ReentrantLock lock;

    public PrintAllPricesRunnable(Vehicle vehicle, ReentrantLock lock) {
        this.vehicle = vehicle;
        this.lock = lock;
    }

    @Override
    public void run() {
        lock.lock();
        try {
            for (double price : vehicle.getModelPrices()) {
                System.out.println("Цена модели: " + price);
            }
        } finally {
            lock.unlock();
        }
    }
}
