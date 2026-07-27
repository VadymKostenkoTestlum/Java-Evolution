package newDemo.java22_25.foreignmemory;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

/**
 * Tiny wrapper around an off-heap int array backed by MemorySegment.
 *
 * Key methods:
 * - allocate(): allocates native memory for the wrapper.
 * - length(): returns the logical array length.
 * - set(): writes one int at the given index.
 * - get(): reads one int at the given index.
 * - checkIndex(): validates wrapper index bounds.
 */
class NativeIntArray {
    private final MemorySegment segment;
    private final int length;

    private NativeIntArray(MemorySegment segment, int length) {
        this.segment = segment;
        this.length = length;
    }

    static NativeIntArray allocate(Arena arena, int length) {
        return new NativeIntArray(arena.allocate(ValueLayout.JAVA_INT, length), length);
    }

    int length() {
        return length;
    }

    void set(int index, int value) {
        checkIndex(index);
        segment.setAtIndex(ValueLayout.JAVA_INT, index, value);
    }

    int get(int index) {
        checkIndex(index);
        return segment.getAtIndex(ValueLayout.JAVA_INT, index);
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= length) {
            throw new IndexOutOfBoundsException("index=" + index + ", length=" + length);
        }
    }
}
