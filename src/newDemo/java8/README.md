# Java 8 presentation demos

Java 8 is the first major "modern Java" milestone in this presentation.

Main story:

- Lambdas made it practical to pass behavior into APIs.
- Functional interfaces kept that behavior strongly typed.
- Streams turned collection processing into readable pipelines.
- Optional made absence explicit in method return types.
- The Date/Time API replaced the awkward `Date` and `Calendar` model.

Recommended live order:

1. `lambdas/Java8LambdasDemo.java`
2. `streams/Java8StreamsDemo.java`
3. `optional/Java8OptionalDemo.java`
4. `datetime/Java8DateTimeDemo.java` as a short extra, if time allows.

All examples intentionally avoid newer Java syntax such as `var`, records,
`List.of`, and `Stream.toList()` so the code still looks like Java 8.

The demo classes contain only the presentation scenario. Small model classes,
repositories, and functional interfaces are placed in separate files so the code
looks closer to a real project structure.

## Official documentation

- [Oracle Java 8 API documentation](https://docs.oracle.com/javase/8/docs/api/)
- [Functional interfaces package](https://docs.oracle.com/javase/8/docs/api/java/util/function/package-summary.html)
- [Stream API package](https://docs.oracle.com/javase/8/docs/api/java/util/stream/package-summary.html)
- [Date and Time API package](https://docs.oracle.com/javase/8/docs/api/java/time/package-summary.html)
- [Optional API](https://docs.oracle.com/javase/8/docs/api/java/util/Optional.html)
