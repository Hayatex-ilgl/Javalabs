package com.mycompany.lab3.threads;

public class PrintPriceRunnable implements Runnable {

    private final TransportSynchronizer _synchronizer;

    public PrintPriceRunnable(TransportSynchronizer synchronizer) {
        _synchronizer = synchronizer;
    }

    @Override
    public void run() {
        while (_synchronizer.canPrintPrice()) {
            try {
                _synchronizer.printPrice();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
