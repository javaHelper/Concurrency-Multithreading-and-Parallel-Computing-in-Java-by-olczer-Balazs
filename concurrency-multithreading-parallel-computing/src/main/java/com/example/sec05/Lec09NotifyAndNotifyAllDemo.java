package com.example.sec05;

public class Lec09NotifyAndNotifyAllDemo {

    public void produce() throws InterruptedException {
        synchronized (this) {
            System.out.println("We are in the producer method...");
            wait(10_000);
            System.out.println("Again producer method...");
        }
    }

    public void consume() throws InterruptedException {
        Thread.sleep(1_000);
        synchronized (this) {
            System.out.println("Consumer method...");
            //notify();
            notifyAll();
            Thread.sleep(3000);
        }
    }

    static void main() {
        Lec09NotifyAndNotifyAllDemo process = new Lec09NotifyAndNotifyAllDemo();

        Thread t1 = new Thread(() -> {
            try {
                process.produce();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                process.consume();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
