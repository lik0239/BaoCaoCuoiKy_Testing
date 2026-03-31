package com.example.semaphorebarrier.core;

import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * One-shot barrier implemented with semaphores.
 * All participating threads must arrive before any thread may continue.
 */
public class SemaphoreBarrier {
    private final int parties;
    private final AtomicInteger arrived = new AtomicInteger(0);
    private final Semaphore mutex = new Semaphore(1);
    private final Semaphore turnstile = new Semaphore(0);

    public SemaphoreBarrier(int parties) {
        if (parties <= 0) {
            throw new IllegalArgumentException("parties must be > 0");
        }
        this.parties = parties;
    }

    public void await() throws InterruptedException {
        mutex.acquire();
        try {
            int current = arrived.incrementAndGet();
            if (current == parties) {
                turnstile.release(parties);
            }
        } finally {
            mutex.release();
        }

        turnstile.acquire();
    }

    public int getParties() {
        return parties;
    }

    public int getArrived() {
        return arrived.get();
    }
}
