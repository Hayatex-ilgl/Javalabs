package com.mycompany.lab3;

import java.util.concurrent.locks.ReentrantLock;

public class PrintAllModelsRunnable implements Runnable {

    private Vehicle vehicle;
    private ReentrantLock lock;

    public PrintAllModelsRunnable(Vehicle vehicle, ReentrantLock lock) {
        this.vehicle = vehicle;
        this.lock = lock;
    }

    @Override
    public void run() {
        lock.lock();
        try {
            for (String model : vehicle.getModelNames()) {
                System.out.println("Модель: " + model);
            }
        } finally {
            lock.unlock();
        }
    }
}
