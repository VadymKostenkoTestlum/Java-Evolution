package newDemo.java14_17.patternmatching;

/**
 * Sample value provider for the pattern-matching demo.
 *
 * Key methods:
 * - values(): returns stable sample values for the demo.
 */
class PatternSamples {
    private PatternSamples() {
    }

    static Object[] values() {
        return new Object[] {
                "hello java",
                11,
                new UserProfile(7, "Grace Hopper"),
                null
        };
    }
}
