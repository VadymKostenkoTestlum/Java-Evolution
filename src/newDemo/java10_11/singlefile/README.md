# Java 11: single-file source-code launch

Before Java 11:

```bash
javac SingleFileDemo.java
java SingleFileDemo
```

Java 11:

```bash
jenv exec java src/newDemo/java10_11/singlefile/SingleFileDemo.java
```

Main message:

This is useful for small demos, scripts, documentation examples, and learning.
It does not replace Maven, Gradle, or a normal project structure.

This file intentionally has no `package` declaration.
