package com.example.sec06;

import java.util.concurrent.Exchanger;

class FirstWorkerExchanger implements Runnable {

    private int counter;
    private Exchanger<Integer> exchanger;

    public FirstWorkerExchanger(Exchanger<Integer> exchanger) {
        this.exchanger = exchanger;
    }

    @Override
    public void run() {

        while (true) {
            counter = counter + 1;
            System.out.println("FirstWorker incremented the counter: " + counter);
            try {
                counter = exchanger.exchange(counter);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class SecondWorkerExchange implements Runnable {

    private int counter;
    private Exchanger<Integer> exchanger;

    public SecondWorkerExchange(Exchanger<Integer> exchanger) {
        this.exchanger = exchanger;
    }

    @Override
    public void run() {

        while (true) {
            counter = counter - 1;
            System.out.println("SecondWorker decremented the counter: " + counter);

            try {
                counter = exchanger.exchange(counter);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Lec06Exchangers {
    static void main() {
        Exchanger<Integer> exchanger = new Exchanger<>();

        new Thread(new FirstWorkerExchanger(exchanger)).start();
        new Thread(new SecondWorkerExchange(exchanger)).start();
    }
}
