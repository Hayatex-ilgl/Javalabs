package com.mycompany.lab3.threads;

import com.mycompany.lab3.Vehicle;

import java.util.concurrent.locks.ReentrantLock;

public class PrintAllModelsRunnable implements Runnable {

    private final Vehicle _vehicle;
    private final ReentrantLock _lock;

    public PrintAllModelsRunnable(Vehicle vehicle, ReentrantLock lock) {
        _vehicle = vehicle;
        _lock = lock;
    }

    @Override
    public void run() {
        _lock.lock();
        try {
            for (String model : _vehicle.getModelNames()) {
                System.out.println("Модель: " + model);
            }
        } finally {
            _lock.unlock();
        }
    }
}
