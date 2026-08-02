# Java 10: var

What this demo shows:

- `var` removes local-variable type noise when the type is obvious;
- `var` is not dynamic typing;
- the compiler infers one static type and keeps it;
- explicit types can still be better when the domain meaning matters.

Main message:

Use `var` to remove noise, not to hide important information.

Files:

- `Java10VarDemo.java` - presentation scenario.
- `Order.java`, `OrderSamples.java` - sample generic-heavy model.
- `RiskScore.java` - example where explicit type improves readability.

## Official documentation

- [Oracle Java SE 10 language updates: local-variable type inference](https://docs.oracle.com/javase/10/language/toc.htm)
- [Oracle Java SE 11 language changes: var in lambda parameters](https://docs.oracle.com/en/java/javase/11/language/java-language-changes-release.html)
- [BigDecimal](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/math/BigDecimal.html)
- [ArrayList](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/ArrayList.html)
