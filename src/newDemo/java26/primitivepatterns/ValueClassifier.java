package newDemo.java26.primitivepatterns;

/**
 * Classifier that demonstrates pattern switch over boxed Object values.
 *
 * Key methods:
 * - describe(): converts a value or domain result into presentation text.
 */
class ValueClassifier {
    private ValueClassifier() {
    }

    static String describe(Object value) {
        return switch (value) {
            case null -> "null";
            case Integer intValue -> "Integer object: " + intValue;
            case Long longValue -> "Long object: " + longValue;
            case Double doubleValue -> "Double object: " + doubleValue;
            default -> "Other object: " + value;
        };
    }
}
