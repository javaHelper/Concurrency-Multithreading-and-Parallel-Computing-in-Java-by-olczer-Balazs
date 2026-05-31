package com.example.sec05;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class MyWorker {

    private Lock lock = new ReentrantLock();
    private Condition condition = lock.newCondition();

    public void produce() throws InterruptedException {
        lock.lock();

        System.out.println("Producer method...");
        condition.await();

        System.out.println("Producer method again...");
    }

    public void consume() throws InterruptedException {
        lock.lock();

        Thread.sleep(2000);
        System.out.println("Consumer method...");

        Thread.sleep(3000);
        condition.signal();
        lock.unlock();
    }
}

class MyMainApp {
    static void main() {
        final MyWorker worker = new MyWorker();
        Thread t1 = new Thread(() -> {
            try {
                worker.produce();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                worker.consume();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        t1.start();
        t2.start();
    }
}

