# Foreign Function & Memory API

What this demo shows:

- `Arena` controls memory lifetime;
- `MemorySegment` represents off-heap memory;
- `ValueLayout` describes how values are read and written;
- a small wrapper around native memory.

Main message:

The Foreign Function & Memory API is important for native interop, high
performance libraries, and off-heap data structures.

Files:

- `Java22ForeignMemoryDemo.java` - presentation scenario.
- `NativeIntArray.java` - tiny wrapper around a native memory segment.

## Official documentation

- [Foreign Function and Memory API guide](https://docs.oracle.com/en/java/javase/22/core/foreign-function-and-memory-api.html)
- [Arena](https://docs.oracle.com/en/java/javase/22/docs/api/java.base/java/lang/foreign/Arena.html)
- [MemorySegment](https://docs.oracle.com/en/java/javase/22/docs/api/java.base/java/lang/foreign/MemorySegment.html)
- [ValueLayout](https://docs.oracle.com/en/java/javase/22/docs/api/java.base/java/lang/foreign/ValueLayout.html)
