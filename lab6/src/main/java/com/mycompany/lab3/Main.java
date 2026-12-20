package com.mycompany.lab3;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class Main {

    public static void main(String[] args) throws Exception {
        Car car = new Car("Toyota", 3);
        car.setModelName("Model1", "Corolla");
        car.setModelName("Model2", "Camry");
        car.setModelName("Model3", "RAV4");
        car.setModelPrice("Corolla", 25000);
        car.setModelPrice("Camry", 32000);
        car.setModelPrice("RAV4", 38000);

        runThreadExample(car);
        runSynchronizedExample(car);
        runLockExample(car);
        runExecutorExample();
        runBlockingQueueExample();
    }

    private static void runThreadExample(Vehicle vehicle) throws InterruptedException {
        System.out.println("ЗАДАНИЕ 1: ПОТОКИ THREAD");

        PrintModelsThread modelsThread = new PrintModelsThread(vehicle);
        PrintPricesThread pricesThread = new PrintPricesThread(vehicle);

        modelsThread.setPriority(Thread.MAX_PRIORITY);
        pricesThread.setPriority(Thread.MIN_PRIORITY);

        modelsThread.start();
        pricesThread.start();

        modelsThread.join();
        pricesThread.join();
        System.out.println();
    }

    private static void runSynchronizedExample(Vehicle vehicle) throws InterruptedException {
        System.out.println("ЗАДАНИЕ 2: ЧЕРЕДОВАНИЕ МОДЕЛИ И ЦЕНЫ");

        TransportSynchronizer synchronizer = new TransportSynchronizer(vehicle);
        Thread modelsThread = new Thread(new PrintModelRunnable(synchronizer));
        Thread pricesThread = new Thread(new PrintPriceRunnable(synchronizer));

        modelsThread.start();
        pricesThread.start();

        modelsThread.join();
        pricesThread.join();
        System.out.println();
    }

    private static void runLockExample(Vehicle vehicle) throws InterruptedException {
        System.out.println("ЗАДАНИЕ 3: ВЫВОД С REENTRANTLOCK");

        ReentrantLock lock = new ReentrantLock();
        Thread modelsThread = new Thread(new PrintAllModelsRunnable(vehicle, lock));
        Thread pricesThread = new Thread(new PrintAllPricesRunnable(vehicle, lock));

        modelsThread.start();
        pricesThread.start();

        modelsThread.join();
        pricesThread.join();
        System.out.println();
    }

    private static void runExecutorExample() throws Exception {
        System.out.println("ЗАДАНИЕ 4: ПУЛ ПОТОКОВ");

        Vehicle[] vehicles = {
            new Car("Toyota", 2),
            new Motorcycle("Honda", 2),
            new Scooter("Suzuki", 2),
            new Moped("Yamaha", 2)
        };

        ExecutorService executor = Executors.newFixedThreadPool(2);

        for (Vehicle vehicle : vehicles) {
            executor.execute(new PrintBrandRunnable(vehicle));
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
        System.out.println();
    }

    private static void runBlockingQueueExample() throws InterruptedException {
        System.out.println("ЗАДАНИЕ 5: БЛОКИРУЮЩАЯ ОЧЕРЕДЬ");

        String[] fileNames = {
            "brands/brand1.txt",
            "brands/brand2.txt",
            "brands/brand3.txt",
            "brands/brand4.txt",
            "brands/brand5.txt"
        };

        BlockingQueue<Vehicle> queue = new ArrayBlockingQueue<>(2);
        Thread[] readerThreads = new Thread[fileNames.length];

        for (int i = 0; i < fileNames.length; i++) {
            readerThreads[i] = new Thread(
                    new VehicleFileReaderRunnable(fileNames[i], queue));
            readerThreads[i].start();
        }

        for (int i = 0; i < fileNames.length; i++) {
            Vehicle vehicle = queue.take();
            System.out.println("Из очереди получена марка: " + vehicle.getBrand());
        }

        for (Thread thread : readerThreads) {
            thread.join();
        }
    }
}
