# JEP 526: Lazy Constants

What this demo shows:

- `LazyConstant.of(...)`;
- `isInitialized()` before and after first access;
- supplier runs at most once;
- second `get()` returns the same object.

Main message:

Lazy constants make lazy initialization explicit and reusable.

Files:

- `Java26LazyConstantsDemo.java` - presentation scenario.
- `ServiceConfig.java` - loaded value.
- `ServiceConfigLoader.java` - supplier and initialization counter.

## Official documentation

- [LazyConstant](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/lang/LazyConstant.html)
- [Supplier](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/function/Supplier.html)
- [Optional](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/Optional.html)
- [JEP 526: Lazy Constants](https://openjdk.org/jeps/526)
