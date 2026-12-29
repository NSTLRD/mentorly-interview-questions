import java.time.Duration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

/**
 * Run it with two versions of Java and compare the last line:
 *   java senior/benchmarks/VirtualThreadsDemo.java
 */
public class VirtualThreadsDemo {

    static final int TASKS = 1_000;

    public static void main(String[] args) {
        int cores = Runtime.getRuntime().availableProcessors();
        Semaphore connections = new Semaphore(10);
        run(Executors.newVirtualThreadPerTaskExecutor(), VirtualThreadsDemo::sleep); // warm up

        String version = System.getProperty("java.specification.version");
        System.out.printf("Java %s, %d cores, %,d tasks%n", version, cores, TASKS);
        print("waiting, pool of 100 threads", run(Executors.newFixedThreadPool(100), VirtualThreadsDemo::sleep));
        print("waiting, virtual threads", run(Executors.newVirtualThreadPerTaskExecutor(), VirtualThreadsDemo::sleep));
        print("CPU work, one thread per core", run(Executors.newFixedThreadPool(cores), VirtualThreadsDemo::work));
        print("CPU work, virtual threads", run(Executors.newVirtualThreadPerTaskExecutor(), VirtualThreadsDemo::work));
        print("10 connections, virtual threads", run(Executors.newVirtualThreadPerTaskExecutor(), () -> {
            connections.acquireUninterruptibly();
            sleep();
            connections.release();
        }));
        print("synchronized, virtual threads", run(Executors.newVirtualThreadPerTaskExecutor(), () -> {
            synchronized (new Object()) {
                sleep();
            }
        }));
    }

    static long run(ExecutorService executor, Runnable task) {
        long start = System.nanoTime();
        try (executor) {
            for (int i = 0; i < TASKS; i++) {
                executor.submit(task);
            }
        }
        return Duration.ofNanos(System.nanoTime() - start).toMillis();
    }

    static void print(String name, long millis) {
        System.out.printf("%-34s %,7d ms%n", name, millis);
    }

    static void sleep() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    static void work() {
        long total = 0;
        for (int i = 0; i < 20_000_000; i++) {
            total += i % 7;
        }
        if (total == 42) {
            System.out.println(total);
        }
    }
}
