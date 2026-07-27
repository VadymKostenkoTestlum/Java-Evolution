package newDemo.java19_21.virtualthreads;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Presentation demo for Java 21 virtual threads. It compares a fixed platform-thread pool with a virtual-thread-per-task executor on blocking I/O-like work.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - runScenario(): runs one executor scenario and prints elapsed time.
 */
public class Java21VirtualThreadsDemo {

    private static final int TASK_COUNT = 200;
    private static final Duration SIMULATED_IO = Duration.ofMillis(100);

    public static void main(String[] args) throws Exception {
        System.out.println("=== Java 21: virtual threads ===");
        System.out.println("Tasks: " + TASK_COUNT + ", each simulates " + SIMULATED_IO.toMillis() + " ms of I/O");
        System.out.println();

        runScenario("Fixed platform thread pool with 10 threads", Executors.newFixedThreadPool(10));
        runScenario("Virtual thread per task executor", Executors.newVirtualThreadPerTaskExecutor());

        System.out.println("Presentation point:");
        System.out.println("Virtual threads are great for many blocking I/O tasks.");
        System.out.println("They do not make CPU-bound algorithms automatically faster.");
    }

    private static void runScenario(String label, ExecutorService executor) throws Exception {
        Timing timing = Timing.start();

        try (executor) {
            List<Future<String>> futures = new ArrayList<Future<String>>();

            for (int i = 1; i <= TASK_COUNT; i++) {
                futures.add(executor.submit(new BlockingTask(i, SIMULATED_IO)));
            }

            int completed = 0;
            for (Future<String> future : futures) {
                future.get();
                completed++;
            }

            System.out.println(label);
            System.out.println("Completed tasks: " + completed);
            System.out.println("Elapsed time:    " + timing.elapsedMillis() + " ms");
            System.out.println();
        }
    }
}
