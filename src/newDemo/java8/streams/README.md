# Streams API

What this demo shows:

- before Java 8: manual iteration and mutable result lists;
- Java 8: stream pipeline with `filter`, `map`, `sorted`, `collect`;
- grouping and aggregation with `Collectors`;
- how lambdas become practical in real collection processing.

Main message:

Streams let us describe the result we want instead of manually controlling
every iteration step.

Files:

- `Java8StreamsDemo.java` - presentation scenario.
- `Order.java`, `Status.java` - small domain model.
- `OrderSamples.java` - sample data for the live demo.

## Official documentation

- [Stream](https://docs.oracle.com/javase/8/docs/api/java/util/stream/Stream.html)
- [Collectors](https://docs.oracle.com/javase/8/docs/api/java/util/stream/Collectors.html)
- [Comparator](https://docs.oracle.com/javase/8/docs/api/java/util/Comparator.html)
- [Map](https://docs.oracle.com/javase/8/docs/api/java/util/Map.html)
