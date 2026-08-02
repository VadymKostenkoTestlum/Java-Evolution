# Compact source files and instance main methods

What this demo shows:

- no explicit class declaration for a tiny program;
- `void main()` instead of `public static void main(String[] args)`;
- useful for learning, documentation, demos, and small scripts.

Main message:

Java is reducing ceremony for small programs without changing how large
applications are normally structured.

Run directly:

```bash
jenv exec java --enable-preview src/newDemo/java22_25/compactsource/CompactSourceDemo.java
```

This file intentionally has no `package` declaration.

## Official documentation

- [Simple source files and instance main methods](https://docs.oracle.com/en/java/javase/24/language/simple-source-files-and-instance-main-methods.html)
- [Java launcher](https://docs.oracle.com/en/java/javase/24/docs/specs/man/java.html)
- [JEP 477: Implicitly Declared Classes and Instance Main Methods](https://openjdk.org/jeps/477)
