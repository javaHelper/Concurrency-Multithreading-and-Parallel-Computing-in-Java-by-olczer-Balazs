package com.example.sec05;

class Runner1 extends Thread {

    @Override
    public void run() {
        for (int i = 0; i < 10; ++i) {
            System.out.println("Runner1: " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class Runner2 extends Thread {

    @Override
    public void run() {
        for (int i = 0; i < 10; ++i) {
            System.out.println("Runner2: " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}


public class Lec05ThreadJoin {
    static void main() {
        System.out.println("Starting the tasks...");
//        Thread t1 = new Thread(new Runner1());
//        Thread t2 = new Thread(new Runner2());

        var t1 = new Runner1();
        var t2 = new Runner2();

        t1.start();
        t2.start();

        // list all threads
        for (Thread t : Thread.getAllStackTraces().keySet()) {
            System.out.println("Thread name: " + t.getName()+", State : "+t.getState());
        }

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Finished the tasks...");
    }
}
