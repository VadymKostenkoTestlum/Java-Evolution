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
