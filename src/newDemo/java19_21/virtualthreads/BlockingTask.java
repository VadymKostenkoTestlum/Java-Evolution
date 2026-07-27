package newDemo.java19_21.virtualthreads;

import java.time.Duration;
import java.util.concurrent.Callable;

/**
 * Callable used by the virtual-threads demo. It simulates a blocking I/O operation with Thread.sleep.
 *
 * Key methods:
 * - call(): executes the simulated blocking task.
 */
class BlockingTask implements Callable<String> {
    private final int id;
    private final Duration simulatedIo;

    BlockingTask(int id, Duration simulatedIo) {
        this.id = id;
        this.simulatedIo = simulatedIo;
    }

    @Override
    public String call() throws Exception {
        // This represents blocking I/O: HTTP, DB, queue, or external service wait.
        Thread.sleep(simulatedIo);
        return "task-" + id + " completed on " + Thread.currentThread();
    }
}
