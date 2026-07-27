package newDemo.java26.lazyconstants;

import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Loader used by the LazyConstant demo. It counts how many times initialization actually happens.
 *
 * Key methods:
 * - load(): loads ServiceConfig and increments the initialization counter.
 * - initializationCount(): returns how many times the lazy supplier has run.
 */
class ServiceConfigLoader {
    private static final AtomicInteger INITIALIZATION_COUNT = new AtomicInteger();

    private ServiceConfigLoader() {
    }

    static ServiceConfig load() {
        int count = INITIALIZATION_COUNT.incrementAndGet();
        System.out.println("Initializing config, count=" + count);
        return new ServiceConfig(
                "orders-service",
                UUID.randomUUID().toString(),
                Instant.now()
        );
    }

    static int initializationCount() {
        return INITIALIZATION_COUNT.get();
    }
}
