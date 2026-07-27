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
