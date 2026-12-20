package com.mycompany.lab3;

public class PrintPriceRunnable implements Runnable {

    private TransportSynchronizer synchronizer;

    public PrintPriceRunnable(TransportSynchronizer synchronizer) {
        this.synchronizer = synchronizer;
    }

    @Override
    public void run() {
        while (synchronizer.canPrintPrice()) {
            try {
                synchronizer.printPrice();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
