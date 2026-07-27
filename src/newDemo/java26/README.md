# Java 26 presentation demos

Java 26 is the final focus of the presentation.

Main story:

- Final fields move toward real integrity.
- Structured concurrency gives concurrent work a controlled lifecycle.
- Primitive patterns continue the pattern matching story.
- HTTP/3 evolves the Java 11 HTTP Client API.
- Lazy constants make lazy initialization explicit.

Recommended live order:

1. `finalfields/Java26FinalMeansFinalDemo.java`
2. `structuredconcurrency/Java26StructuredConcurrencyDemo.java`
3. `primitivepatterns/Java26PrimitivePatternsDemo.java`
4. `http3/Java26Http3ClientDemo.java`
5. `lazyconstants/Java26LazyConstantsDemo.java`

Compile:

```bash
jenv exec javac --release 26 --enable-preview -d /tmp/newdemo-java26-classes $(find src/newDemo/java26 -name '*.java')
```

Run:

```bash
jenv exec java --enable-preview -cp /tmp/newdemo-java26-classes newDemo.java26.structuredconcurrency.Java26StructuredConcurrencyDemo
```
