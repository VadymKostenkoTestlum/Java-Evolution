package newDemo.java22_25.foreignmemory;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

/**
 * Presentation demo for Foreign Function & Memory API. It shows off-heap memory allocation and access through MemorySegment and Arena.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - singleValue(): allocates and reads one off-heap int.
 * - nativeArrayWrapper(): uses NativeIntArray to write and read several off-heap ints.
 */
public class Java22ForeignMemoryDemo {

    public static void main(String[] args) {
        singleValue();
        nativeArrayWrapper();
    }

    private static void singleValue() {
        System.out.println("=== 1. Allocate one off-heap int ===");

        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(ValueLayout.JAVA_INT);

            segment.set(ValueLayout.JAVA_INT, 0, 11);
            int value = segment.get(ValueLayout.JAVA_INT, 0);

            System.out.println("Value from off-heap memory: " + value);
        }

        System.out.println();
    }

    private static void nativeArrayWrapper() {
        System.out.println("=== 2. NativeIntArray wrapper ===");

        try (Arena arena = Arena.ofConfined()) {
            NativeIntArray numbers = NativeIntArray.allocate(arena, 4);

            for (int i = 0; i < numbers.length(); i++) {
                numbers.set(i, (i + 1) * 10);
            }

            int sum = 0;
            for (int i = 0; i < numbers.length(); i++) {
                int value = numbers.get(i);
                System.out.println("numbers[" + i + "] = " + value);
                sum += value;
            }

            System.out.println("Sum: " + sum);
        }

        // Presentation point:
        // The Arena closes the memory lifetime.
        // Most backend code does not need this, but platform/libraries often do.
        System.out.println();
    }
}
