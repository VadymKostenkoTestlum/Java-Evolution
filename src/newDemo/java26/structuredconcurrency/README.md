# JEP 525: Structured Concurrency

What this demo shows:

- `StructuredTaskScope.open(...)`;
- `Joiner.allSuccessfulOrThrow()`;
- `fork`;
- `join`;
- success path;
- failure path.

Main message:

Structured concurrency turns scattered concurrent tasks into one controlled unit
of work.

Files:

- `Java26StructuredConcurrencyDemo.java` - presentation scenario.
- `DashboardService.java` - structured concurrency scope.
- `UserClient.java`, `AccountClient.java`, `RecommendationClient.java` - simulated clients.

## Official documentation

- [StructuredTaskScope](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/concurrent/StructuredTaskScope.html)
- [StructuredTaskScope.Joiner](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/concurrent/StructuredTaskScope.Joiner.html)
- [Callable](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/concurrent/Callable.html)
- [JEP 525: Structured Concurrency](https://openjdk.org/jeps/525)
