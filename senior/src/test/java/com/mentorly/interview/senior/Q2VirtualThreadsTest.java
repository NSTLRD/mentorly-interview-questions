package com.mentorly.interview.senior;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

import org.junit.jupiter.api.Test;

/** Wide margins on purpose: the order of magnitude matters, not the exact number. */
class Q2VirtualThreadsTest {

    private static final Duration WAIT = Duration.ofMillis(100);

    @Test
    void waitingScalesWithVirtualThreads() {
        long poolOf100 = millis(Executors.newFixedThreadPool(100), 1_000, Q2VirtualThreadsTest::sleep);
        long virtual = millis(Executors.newVirtualThreadPerTaskExecutor(), 1_000, Q2VirtualThreadsTest::sleep);

        assertThat(poolOf100).isGreaterThanOrEqualTo(1_000);
        assertThat(virtual).isLessThan(poolOf100 / 2);
    }

    @Test
    void tenConnectionsAreStillTenConnections() {
        Semaphore connections = new Semaphore(10);

        long virtual = millis(Executors.newVirtualThreadPerTaskExecutor(), 100, () -> {
            connections.acquireUninterruptibly();
            try {
                sleep();
            } finally {
                connections.release();
            }
        });

        assertThat(virtual).isGreaterThanOrEqualTo(1_000);
    }

    @Test
    void synchronizedDoesNotPinAnymore() {
        int tasks = Runtime.getRuntime().availableProcessors() * 20;
        long pinned = 20 * WAIT.toMillis(); // What Java 21 needs: one carrier per waiting task

        long virtual = millis(Executors.newVirtualThreadPerTaskExecutor(), tasks, () -> {
            synchronized (new Object()) {
                sleep();
            }
        });

        assertThat(virtual).isLessThan(pinned / 2);
    }

    private static long millis(ExecutorService executor, int tasks, Runnable task) {
        long start = System.nanoTime();
        try (executor) {
            for (int i = 0; i < tasks; i++) {
                executor.submit(task);
            }
        }
        return Duration.ofNanos(System.nanoTime() - start).toMillis();
    }

    private static void sleep() {
        try {
            Thread.sleep(WAIT);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
