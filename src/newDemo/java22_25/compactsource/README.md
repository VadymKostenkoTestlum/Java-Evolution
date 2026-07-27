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
