package com.example.sec05;

class Work1 extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Work1: " + i);
        }
    }
}

class Work2 extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Work2: " + i);
        }
    }
}

public class Lec04ThreadUsingThread {
    static void main() {
        var t1 = new Work1();
        var t2 = new Work2();
        t1.start();
        t2.start();
    }
}
