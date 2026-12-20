package com.mycompany.lab3;

public class TransportSynchronizer {

    private Vehicle vehicle;
    private volatile int current = 0;
    private Object lock = new Object();
    private boolean modelPrinted = false;

    public TransportSynchronizer(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void printPrice() throws InterruptedException {
        synchronized (lock) {
            if (current >= vehicle.getSize()) {
                throw new InterruptedException("Все цены уже выведены");
            }

            while (!modelPrinted) {
                lock.wait();
            }

            double price = vehicle.getModelPrices()[current];
            System.out.println("Цена модели: " + price);
            current++;
            modelPrinted = false;
            lock.notifyAll();
        }
    }

    public void printModel() throws InterruptedException {
        synchronized (lock) {
            if (current >= vehicle.getSize()) {
                throw new InterruptedException("Все модели уже выведены");
            }

            while (modelPrinted) {
                lock.wait();
            }

            String model = vehicle.getModelNames()[current];
            System.out.println("Модель: " + model);
            modelPrinted = true;
            lock.notifyAll();
        }
    }

    public boolean canPrintPrice() {
        return current < vehicle.getSize();
    }

    public boolean canPrintModel() {
        return current < vehicle.getSize();
    }
}
