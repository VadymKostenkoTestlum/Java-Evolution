package newDemo.java26.primitivepatterns;

/**
 * Classifier that demonstrates primitive patterns in switch over double values.
 *
 * Key methods:
 * - classify(): classifies a primitive measurement with switch patterns.
 */
class MeasurementClassifier {
    private MeasurementClassifier() {
    }

    static String classify(double value) {
        return switch (value) {
            case double d when Double.isNaN(d) -> "not a number";
            case int i when i < 0 -> "negative whole number: " + i;
            case int i -> "whole number that fits in int: " + i;
            case long l -> "whole number that needs long: " + l;
            case double d -> "fractional value: " + d;
        };
    }
}
