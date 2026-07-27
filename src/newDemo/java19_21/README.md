# Java 19-21 presentation demos

Java 19-21 is the "concurrency shift and pattern matching maturity" part of the
presentation.

Main story:

- Virtual threads make blocking-style I/O code scalable again.
- Pattern matching for `switch` makes domain handling more declarative.
- Record patterns unpack immutable data directly in patterns.
- Sequenced collections add a common API for ordered collections.

Recommended live order:

1. `virtualthreads/Java21VirtualThreadsDemo.java`
2. `patternswitch/Java21PatternSwitchDemo.java`
3. `recordpatterns/Java21RecordPatternsDemo.java`
4. `sequencedcollections/Java21SequencedCollectionsDemo.java` as a short API extra.

Connection to Java 26:

- Java 21 virtual threads prepare the ground for structured concurrency.
- Java 21 pattern switch and record patterns prepare the ground for Java 26
  primitive patterns.
