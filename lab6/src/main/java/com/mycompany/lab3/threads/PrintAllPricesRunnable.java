package com.mycompany.lab3.threads;

import com.mycompany.lab3.Vehicle;

import java.util.concurrent.locks.ReentrantLock;

public class PrintAllPricesRunnable implements Runnable {

    private final Vehicle _vehicle;
    private final ReentrantLock _lock;

    public PrintAllPricesRunnable(Vehicle vehicle, ReentrantLock lock) {
        _vehicle = vehicle;
        _lock = lock;
    }

    @Override
    public void run() {
        _lock.lock();
        try {
            for (double price : _vehicle.getModelPrices()) {
                System.out.println("Цена модели: " + price);
            }
        } finally {
            _lock.unlock();
        }
    }
}
