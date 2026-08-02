# Java 14-17 presentation demos

Java 14-17 is the "modern data modeling and safer control flow" part of the
presentation.

Main story:

- Switch expressions make control flow safer and less verbose.
- Records reduce boilerplate for immutable data carriers.
- Sealed classes model closed domains.
- Pattern matching for `instanceof` removes manual casts and prepares the path
  toward richer pattern matching in Java 21 and Java 26.

Recommended live order:

1. `records/Java16RecordsDemo.java`
2. `sealed/Java17SealedClassesDemo.java`
3. `patternmatching/Java16PatternMatchingDemo.java`
4. `switches/Java14SwitchExpressionsDemo.java` as a quick extra.

The demo classes contain only presentation scenarios. Models and helper classes
are placed in separate files.

## Official documentation

- [Switch expressions and statements](https://docs.oracle.com/en/java/javase/17/language/switch-expressions-and-statements.html)
- [Records](https://docs.oracle.com/en/java/javase/17/language/records.html)
- [Sealed classes and interfaces](https://docs.oracle.com/en/java/javase/17/language/sealed-classes-and-interfaces.html)
- [Pattern matching for instanceof](https://docs.oracle.com/en/java/javase/17/language/pattern-matching-instanceof.html)
- [Java 17 API documentation](https://docs.oracle.com/en/java/javase/17/docs/api/)
