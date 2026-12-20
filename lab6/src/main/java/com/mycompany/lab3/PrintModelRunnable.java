package com.mycompany.lab3;

public class PrintModelRunnable implements Runnable {

    private TransportSynchronizer synchronizer;

    public PrintModelRunnable(TransportSynchronizer synchronizer) {
        this.synchronizer = synchronizer;
    }

    @Override
    public void run() {
        while (synchronizer.canPrintModel()) {
            try {
                synchronizer.printModel();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
