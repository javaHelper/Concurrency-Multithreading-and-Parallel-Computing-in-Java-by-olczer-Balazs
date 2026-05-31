package com.example.sec06;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

class FirstWorkerPriorityBlocking implements Runnable{
    private BlockingQueue<String> blockingQueue;

    public FirstWorkerPriorityBlocking(BlockingQueue<String> blockingQueue) {
        this.blockingQueue = blockingQueue;
    }

    @Override
    public void run() {
        try {
            blockingQueue.put("B");
            blockingQueue.put("H");
            blockingQueue.put("F");
            Thread.sleep(1000);
            blockingQueue.put("A");
            Thread.sleep(1000);
            blockingQueue.put("E");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class SecondWorkerPriorityBlocking implements Runnable {

    private BlockingQueue<String> blockingQueue;

    public SecondWorkerPriorityBlocking(BlockingQueue<String> blockingQueue) {
        this.blockingQueue = blockingQueue;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(5000);
            System.out.println(blockingQueue.take());
            Thread.sleep(1000);
            System.out.println(blockingQueue.take());
            Thread.sleep(1000);
            System.out.println(blockingQueue.take());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}


public class Lec07PriorityBlockingQueues {
    static void main() {
        BlockingQueue<String> queue = new PriorityBlockingQueue<>();

        FirstWorkerPriorityBlocking firstWorker = new FirstWorkerPriorityBlocking(queue);
        SecondWorkerPriorityBlocking secondWorker = new SecondWorkerPriorityBlocking(queue);

        new Thread(firstWorker).start();
        new Thread(secondWorker).start();
    }
}
