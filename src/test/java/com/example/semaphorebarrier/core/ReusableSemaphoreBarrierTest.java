package com.example.semaphorebarrier.core;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReusableSemaphoreBarrierTest {

    @Test
    void shouldWorkAcrossTwoRounds() throws Exception {
        ReusableSemaphoreBarrier barrier = new ReusableSemaphoreBarrier(3);
        List<String> events = Collections.synchronizedList(new ArrayList<>());

        var executor = Executors.newFixedThreadPool(3);
        try {
            for (int i = 1; i <= 3; i++) {
                final int workerId = i;
                executor.submit(() -> {
                    events.add("round1-before-" + workerId);
                    barrier.await();
                    events.add("round1-after-" + workerId);

                    Thread.sleep(50L * workerId);

                    events.add("round2-before-" + workerId);
                    barrier.await();
                    events.add("round2-after-" + workerId);
                    return null;
                });
            }

            executor.shutdown();
            assertTrue(executor.awaitTermination(3, TimeUnit.SECONDS));

            long round1Before = events.stream().filter(e -> e.startsWith("round1-before")).count();
            long round2Before = events.stream().filter(e -> e.startsWith("round2-before")).count();
            assertEquals(3, round1Before);
            assertEquals(3, round2Before);
        } finally {
            executor.shutdownNow();
        }
    }
}
