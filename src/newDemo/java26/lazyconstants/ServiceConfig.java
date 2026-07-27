package newDemo.java26.lazyconstants;

import java.time.Instant;

/**
 * Record value loaded lazily by the LazyConstant demo.
 *
 * Record components: String serviceName; String instanceId; Instant createdAt.
 */
record ServiceConfig(String serviceName, String instanceId, Instant createdAt) {
}
