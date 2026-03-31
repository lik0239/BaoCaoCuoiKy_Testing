package com.example.semaphorebarrier.core;

import java.util.concurrent.Semaphore;

/**
 * Reusable barrier using the two-turnstile pattern from classical semaphore design.
 */
public class ReusableSemaphoreBarrier {
    private final int parties;
    private int count = 0;
    private final Semaphore mutex = new Semaphore(1);
    private final Semaphore turnstile = new Semaphore(0);
    private final Semaphore turnstile2 = new Semaphore(1);

    public ReusableSemaphoreBarrier(int parties) {
        if (parties <= 0) {
            throw new IllegalArgumentException("parties must be > 0");
        }
        this.parties = parties;
    }

    public void await() throws InterruptedException {
        phaseOne();
        phaseTwo();
    }

    private void phaseOne() throws InterruptedException {
        mutex.acquire();
        count++;
        if (count == parties) {
            turnstile2.acquire();
            turnstile.release(parties);
        }
        mutex.release();

        turnstile.acquire();
        turnstile.release();
    }

    private void phaseTwo() throws InterruptedException {
        mutex.acquire();
        count--;
        if (count == 0) {
            turnstile.acquire();
            turnstile2.release(parties);
        }
        mutex.release();

        turnstile2.acquire();
        turnstile2.release();
    }

    public int getParties() {
        return parties;
    }
}
