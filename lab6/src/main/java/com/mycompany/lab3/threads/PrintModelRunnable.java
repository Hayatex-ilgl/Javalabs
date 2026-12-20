package com.mycompany.lab3.threads;

public class PrintModelRunnable implements Runnable {

    private final TransportSynchronizer _synchronizer;

    public PrintModelRunnable(TransportSynchronizer synchronizer) {
        _synchronizer = synchronizer;
    }

    @Override
    public void run() {
        while (_synchronizer.canPrintModel()) {
            try {
                _synchronizer.printModel();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
