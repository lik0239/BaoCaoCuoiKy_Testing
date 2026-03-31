package com.example.semaphorebarrier.core;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SemaphoreBarrierTest {

    @Test
    void shouldBlockUntilAllThreadsArrive() throws Exception {
        SemaphoreBarrier barrier = new SemaphoreBarrier(3);
        CountDownLatch ready = new CountDownLatch(2);
        AtomicBoolean passed = new AtomicBoolean(false);

        var executor = Executors.newFixedThreadPool(3);
        try {
            executor.submit(() -> {
                ready.countDown();
                barrier.await();
                passed.set(true);
                return null;
            });
            executor.submit(() -> {
                ready.countDown();
                barrier.await();
                passed.set(true);
                return null;
            });

            ready.await(1, TimeUnit.SECONDS);
            Thread.sleep(200);
            assertFalse(passed.get(), "Threads should still be blocked before the last party arrives");

            Future<?> last = executor.submit(() -> {
                barrier.await();
                passed.set(true);
                return null;
            });

            last.get(1, TimeUnit.SECONDS);
            Thread.sleep(100);
            assertTrue(passed.get(), "Threads should be released after the last party arrives");
        } finally {
            executor.shutdownNow();
        }
    }

    @Test
    void shouldReleaseAllThreadsOnlyAfterLastArrival() throws Exception {
        SemaphoreBarrier barrier = new SemaphoreBarrier(4);
        List<String> order = Collections.synchronizedList(new ArrayList<>());
        var executor = Executors.newFixedThreadPool(4);
        try {
            for (int i = 1; i <= 4; i++) {
                final int index = i;
                executor.submit(() -> {
                    order.add("before-" + index);
                    Thread.sleep(index * 50L);
                    barrier.await();
                    order.add("after-" + index);
                    return null;
                });
            }
            executor.shutdown();
            assertTrue(executor.awaitTermination(2, TimeUnit.SECONDS));

            long beforeCount = order.stream().filter(s -> s.startsWith("before")).count();
            int firstAfterIndex = -1;
            for (int i = 0; i < order.size(); i++) {
                if (order.get(i).startsWith("after")) {
                    firstAfterIndex = i;
                    break;
                }
            }

            assertEquals(4, beforeCount);
            assertEquals(4, firstAfterIndex, "All 'before' events must happen before any 'after' event");
        } finally {
            executor.shutdownNow();
        }
    }

    @Test
    void shouldRejectInvalidPartyCount() {
        assertThrows(IllegalArgumentException.class, () -> new SemaphoreBarrier(0));
    }
}
