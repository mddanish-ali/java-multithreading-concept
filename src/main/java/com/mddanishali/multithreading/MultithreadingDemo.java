package com.mddanishali.multithreading;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public final class MultithreadingDemo {
    private static final int THREAD_COUNT = 3;
    private static final int INCREMENTS_PER_THREAD = 5;

    private MultithreadingDemo() {
    }

    public static void main(String[] args) throws InterruptedException {
        AtomicInteger counter = new AtomicInteger();
        List<Thread> workers = new ArrayList<>();

        for (int workerNumber = 1; workerNumber <= THREAD_COUNT; workerNumber++) {
            int currentWorker = workerNumber;
            Thread worker = new Thread(() -> runWorker(counter, currentWorker), "worker-" + currentWorker);
            workers.add(worker);
            worker.start();
        }

        for (Thread worker : workers) {
            worker.join();
        }

        System.out.println("Final counter value: " + counter.get());
    }

    private static void runWorker(AtomicInteger counter, int workerNumber) {
        for (int iteration = 0; iteration < INCREMENTS_PER_THREAD; iteration++) {
            counter.incrementAndGet();
        }

        System.out.println("Worker " + workerNumber + " completed.");
    }
}
