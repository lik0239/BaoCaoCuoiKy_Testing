package com.example.semaphorebarrier.app;

import com.example.semaphorebarrier.core.SemaphoreBarrier;
import com.example.semaphorebarrier.util.EventLogger;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int parties = args.length > 0 ? Integer.parseInt(args[0]) : 5;
        SemaphoreBarrier barrier = new SemaphoreBarrier(parties);
        EventLogger logger = new EventLogger();
        List<Thread> workers = new ArrayList<>();

        System.out.println("=== semaphore-barrier demo ===");
        System.out.println("Parties: " + parties);
        System.out.println("Expectation: no worker passes the barrier until all workers have arrived.\n");

        for (int i = 1; i <= parties; i++) {
            Thread thread = new Thread(
                    new WorkerTask("worker-" + i, barrier, logger, 300, 1500),
                    "worker-" + i
            );
            workers.add(thread);
            thread.start();
        }

        for (Thread worker : workers) {
            worker.join();
        }

        System.out.println("\nAll workers finished.");
        System.out.println("Captured events: " + logger.getEvents().size());
    }
}
