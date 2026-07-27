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
