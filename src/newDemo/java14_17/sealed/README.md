# Java 17: sealed classes

What this demo shows:

- sealed interface;
- permitted implementations;
- closed domain model;
- formatter that handles all known payment results.

Main message:

Sealed classes let the API author say: these are the only valid shapes of this
concept.

Files:

- `Java17SealedClassesDemo.java` - presentation scenario.
- `PaymentResult.java` - sealed interface.
- `PaymentSuccess.java`, `PaymentFailure.java`, `PaymentPending.java` - permitted records.
- `PaymentResultFormatter.java` - handling logic.

## Official documentation

- [Sealed classes and interfaces language guide](https://docs.oracle.com/en/java/javase/17/language/sealed-classes-and-interfaces.html)
- [Class API: sealed-class reflection methods](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Class.html)
- [Modifier API](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/reflect/Modifier.html)
