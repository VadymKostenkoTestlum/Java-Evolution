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
