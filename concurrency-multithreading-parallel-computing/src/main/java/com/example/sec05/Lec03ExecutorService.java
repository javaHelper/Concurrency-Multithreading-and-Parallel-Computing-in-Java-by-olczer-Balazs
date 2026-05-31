package com.example.sec05;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

/**
 *
 * - semaphore maintains a set of permits
 * - acquire() -> if a permit is available then takes it
 * - release() -> adds a permit
 * <p>
 * Semaphore just keeps a count of the number available
 * new Semaphore(int permits, boolean fair) !!!
 */

enum Downloader {
    INSTANCE;

    private Semaphore semaphore = new Semaphore(5, true);

    public void downloadData() {
        try {
            semaphore.acquire();
            download();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            semaphore.release();
        }
    }

    private void download() {
        System.out.println("Downloading data from the web...");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class Lec03ExecutorService {
    static void main() {
        ExecutorService service = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 12; i++) {
            service.execute(Downloader.INSTANCE::downloadData);
        }
    }
}
