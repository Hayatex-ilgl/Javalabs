package com.mycompany.lab3.threads;

import com.mycompany.lab3.Vehicle;

public class TransportSynchronizer {

    private final Vehicle _vehicle;
    private final Object _lock = new Object();
    private volatile int _current = 0;
    private boolean _set = false; // false — модель, true — цена

    public TransportSynchronizer(Vehicle vehicle) {
        _vehicle = vehicle;
    }

    public void printPrice() throws InterruptedException {
        synchronized (_lock) {
            double[] prices = _vehicle.getModelPrices();

            if (!canPrintPrice()) {
                throw new InterruptedException();
            }

            while (!_set) {
                _lock.wait();
            }

            double price = prices[_current++];
            System.out.println("Цена модели: " + price);
            _set = false;
            _lock.notifyAll();
        }
    }

    public void printModel() throws InterruptedException {
        synchronized (_lock) {
            String[] models = _vehicle.getModelNames();

            if (!canPrintModel()) {
                throw new InterruptedException();
            }

            while (_set) {
                _lock.wait();
            }

            String model = models[_current];
            System.out.println("Модель: " + model);
            _set = true;
            _lock.notifyAll();
        }
    }

    public boolean canPrintPrice() {
        return _current < _vehicle.getSize();
    }

    public boolean canPrintModel() {
        return (!_set && _current < _vehicle.getSize())
                || (_set && _current < _vehicle.getSize() - 1);
    }
}
