package com.example.semaphorebarrier.app;

import com.example.semaphorebarrier.core.SemaphoreBarrier;
import com.example.semaphorebarrier.model.EventType;
import com.example.semaphorebarrier.model.ThreadEvent;
import com.example.semaphorebarrier.util.EventLogger;

import java.time.Instant;
import java.util.concurrent.ThreadLocalRandom;

public class WorkerTask implements Runnable {
    private final String workerName;
    private final SemaphoreBarrier barrier;
    private final EventLogger logger;
    private final long minWorkMillis;
    private final long maxWorkMillis;

    public WorkerTask(String workerName,
                      SemaphoreBarrier barrier,
                      EventLogger logger,
                      long minWorkMillis,
                      long maxWorkMillis) {
        this.workerName = workerName;
        this.barrier = barrier;
        this.logger = logger;
        this.minWorkMillis = minWorkMillis;
        this.maxWorkMillis = maxWorkMillis;
    }

    @Override
    public void run() {
        try {
            logger.log(new ThreadEvent(workerName, EventType.STARTED, Instant.now(), "Worker started"));
            logger.log(new ThreadEvent(workerName, EventType.WORKING, Instant.now(), "Doing pre-barrier work"));

            long delay = ThreadLocalRandom.current().nextLong(minWorkMillis, maxWorkMillis + 1);
            Thread.sleep(delay);

            logger.log(new ThreadEvent(workerName, EventType.REACHED_BARRIER, Instant.now(), "Reached barrier after " + delay + " ms"));
            barrier.await();
            logger.log(new ThreadEvent(workerName, EventType.RELEASED_BARRIER, Instant.now(), "Passed barrier"));

            Thread.sleep(100);
            logger.log(new ThreadEvent(workerName, EventType.FINISHED, Instant.now(), "Worker finished"));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.log(new ThreadEvent(workerName, EventType.INTERRUPTED, Instant.now(), e.getMessage()));
        }
    }
}
