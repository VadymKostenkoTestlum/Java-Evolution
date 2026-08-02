# Optional

What this demo shows:

- before Java 8: methods often returned `null`;
- Java 8: `Optional<T>` makes absence visible in the method signature;
- `map`, `filter`, `orElse`, and `ifPresent`;
- Optional is best used as a return type, not everywhere.

Main message:

Optional does not remove every `null` from Java. It helps API authors make
absence explicit and forces callers to handle it deliberately.

Files:

- `Java8OptionalDemo.java` - presentation scenario.
- `User.java` - small domain model.
- `UserRepository.java` - old null-returning API and Java 8 Optional-returning API.

## Official documentation

- [Optional](https://docs.oracle.com/javase/8/docs/api/java/util/Optional.html)
- [Supplier](https://docs.oracle.com/javase/8/docs/api/java/util/function/Supplier.html)
- [NoSuchElementException](https://docs.oracle.com/javase/8/docs/api/java/util/NoSuchElementException.html)
