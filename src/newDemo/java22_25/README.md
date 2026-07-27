# Java 22-25 presentation demos

Java 22-25 is the bridge section between Java 21 LTS and Java 26.

Main story:

- Compact source files reduce ceremony for small programs.
- Unnamed variables and patterns make unused values intentional.
- Scoped values improve context propagation for server-side code.
- Foreign Function & Memory API standardizes native/off-heap memory access.
- Stream Gatherers continue the Java 8 Streams story.

Recommended live order:

1. `scopedvalues/Java22ScopedValuesDemo.java`
2. `streamgatherers/Java24StreamGatherersDemo.java`
3. `compactsource/CompactSourceDemo.java` as a quick terminal demo.
4. `foreignmemory/Java22ForeignMemoryDemo.java` if the audience is interested in lower-level Java.
5. `unnamed/Java22UnnamedVariablesDemo.java` as a short readability example.

Some examples use preview language/API features in JDK 26, so compile and run
with `--enable-preview`.
