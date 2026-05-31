package com.example.sec05;

class Lec07Synchronized {
    private static int counter = 0;

    public static synchronized void increment() {
        counter++;
    }

    public static void process() {
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                increment();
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

    static void main() {
        process();
        System.out.println(counter);
    }
}
