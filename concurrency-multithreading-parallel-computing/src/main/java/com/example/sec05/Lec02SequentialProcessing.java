package com.example.sec05;

class Worker1 {
    public void execute() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Worker1: " + i);
        }
    }
}

class Worker2 {
    public void execute() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Worker2: " + i);
        }
    }
}

public class Lec02SequentialProcessing {
    static void main() {
        Worker1 Worker1 = new Worker1();
        Worker2 Worker2  = new Worker2();

        Worker1.execute();
        System.out.println("-----------------------------");
        Worker2.execute();
    }
}
