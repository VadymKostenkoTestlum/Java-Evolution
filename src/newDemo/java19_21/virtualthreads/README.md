# Java 21: virtual threads

What this demo shows:

- fixed platform thread pool;
- virtual thread per task executor;
- simulated blocking I/O;
- elapsed time comparison.

Main message:

Virtual threads make blocking-style code scalable again for I/O-bound workloads.
They do not make CPU-bound algorithms magically faster.

Files:

- `Java21VirtualThreadsDemo.java` - presentation scenario.
- `BlockingTask.java` - simulated blocking I/O task.
- `Timing.java` - small timing helper.

## Official documentation

- [Virtual threads guide](https://docs.oracle.com/en/java/javase/21/core/virtual-threads.html)
- [Thread API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Thread.html)
- [Executors API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/Executors.html)
- [ExecutorService API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ExecutorService.html)
