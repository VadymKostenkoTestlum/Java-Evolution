# Java 21: pattern matching for switch

What this demo shows:

- `switch` can match by type;
- `case null` can be handled explicitly;
- pattern switch works naturally with sealed classes and records;
- compiler can check exhaustiveness for sealed domains.

Main message:

Pattern matching for `switch` turns type-based branching into declarative domain
handling.

Files:

- `Java21PatternSwitchDemo.java` - presentation scenario.
- `PaymentResult.java` - sealed interface.
- `PaymentSuccess.java`, `PaymentFailure.java`, `PaymentPending.java` - permitted records.
- `PaymentResultFormatter.java` - pattern switch formatter.

## Official documentation

- [Pattern matching for switch](https://docs.oracle.com/en/java/javase/21/language/pattern-matching-switch.html)
- [Pattern matching overview](https://docs.oracle.com/en/java/javase/21/language/pattern-matching.html)
- [MatchException](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/MatchException.html)
