package main.net;

import java.util.concurrent.Semaphore;

public class SingletonMutex {
    private static SingletonMutex mutex;
    private final Semaphore nonFairBinarySemaphore;

    private SingletonMutex() {
        nonFairBinarySemaphore = new Semaphore(1, false);
    }

    public static SingletonMutex getMutex() {
        if (mutex == null) {
            mutex = new SingletonMutex();
        }
        return mutex;
    }

    public void acquire() {
        try {
            nonFairBinarySemaphore.acquire();
        } catch (InterruptedException e) {
            e.printStackTrace();
            Thread.currentThread().interrupt();
        }
    }

    public void release() {
        nonFairBinarySemaphore.release();
    }
}
