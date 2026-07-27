package newDemo.java19_21.virtualthreads;

import java.time.Duration;
import java.time.Instant;

/**
 * Small timing helper used to measure elapsed time in virtual-thread scenarios.
 *
 * Key methods:
 * - start(): starts the local helper server or creates a timing instance.
 * - elapsedMillis(): returns elapsed milliseconds since the timer was started.
 */
class Timing {
    private final Instant start;

    private Timing(Instant start) {
        this.start = start;
    }

    static Timing start() {
        return new Timing(Instant.now());
    }

    long elapsedMillis() {
        return Duration.between(start, Instant.now()).toMillis();
    }
}
