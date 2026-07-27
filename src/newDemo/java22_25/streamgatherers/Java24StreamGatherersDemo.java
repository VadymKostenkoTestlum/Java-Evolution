package newDemo.java22_25.streamgatherers;

import java.util.stream.Gatherers;

/**
 * Presentation demo for Stream Gatherers. It shows fixed windows, sliding windows, scan, and fold.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - fixedWindows(): demonstrates Gatherers.windowFixed.
 * - slidingWindows(): demonstrates Gatherers.windowSliding.
 * - runningTotals(): demonstrates Gatherers.scan for running totals.
 * - foldSummary(): demonstrates Gatherers.fold for one final summary.
 */
public class Java24StreamGatherersDemo {

    public static void main(String[] args) {
        fixedWindows();
        slidingWindows();
        runningTotals();
        foldSummary();
    }

    private static void fixedWindows() {
        System.out.println("=== 1. Fixed windows ===");

        NumberSamples.numbers().stream()
                .gather(Gatherers.windowFixed(3))
                .forEach(window -> System.out.println("window: " + window));

        System.out.println();
    }

    private static void slidingWindows() {
        System.out.println("=== 2. Sliding windows ===");

        NumberSamples.numbers().stream()
                .gather(Gatherers.windowSliding(3))
                .forEach(window -> System.out.println("sliding: " + window));

        System.out.println();
    }

    private static void runningTotals() {
        System.out.println("=== 3. Running totals with scan ===");

        NumberSamples.numbers().stream()
                .gather(Gatherers.scan(() -> 0, Integer::sum))
                .forEach(total -> System.out.println("running total: " + total));

        System.out.println();
    }

    private static void foldSummary() {
        System.out.println("=== 4. Fold into one summary ===");

        NumberSamples.numbers().stream()
                .gather(Gatherers.fold(() -> "values:", (summary, number) -> summary + " " + number))
                .forEach(System.out::println);

        // Presentation point:
        // Gatherers fill a gap between simple stream operations and manual loops.
        System.out.println();
    }
}
