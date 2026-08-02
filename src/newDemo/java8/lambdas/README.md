# Lambdas and Functional Interfaces

What this demo shows:

- before Java 8: anonymous classes;
- Java 8: lambda expressions;
- lambdas always have a target type;
- functional interfaces are the type behind lambdas;
- built-in functional interfaces from `java.util.function`;
- method references as a shorter form of simple lambdas.

Main message:

Lambda expressions let Java pass behavior as data while staying strongly typed.
This is the foundation for Streams API.

Files:

- `Java8LambdasDemo.java` - presentation scenario.
- `DiscountPolicy.java` - custom functional interface used by the demo.

## Official documentation

- [FunctionalInterface annotation](https://docs.oracle.com/javase/8/docs/api/java/lang/FunctionalInterface.html)
- [Runnable](https://docs.oracle.com/javase/8/docs/api/java/lang/Runnable.html)
- [Predicate](https://docs.oracle.com/javase/8/docs/api/java/util/function/Predicate.html)
- [Function](https://docs.oracle.com/javase/8/docs/api/java/util/function/Function.html)
- [Consumer](https://docs.oracle.com/javase/8/docs/api/java/util/function/Consumer.html)
- [Supplier](https://docs.oracle.com/javase/8/docs/api/java/util/function/Supplier.html)
