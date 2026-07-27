package newDemo.java22_25.streamgatherers;

import java.util.Arrays;
import java.util.List;

/**
 * Sample-number provider for the Stream Gatherers demo.
 *
 * Key methods:
 * - numbers(): returns stable sample numbers for Gatherers examples.
 */
class NumberSamples {
    private NumberSamples() {
    }

    static List<Integer> numbers() {
        return Arrays.asList(1, 2, 3, 4, 5, 6, 7);
    }
}
