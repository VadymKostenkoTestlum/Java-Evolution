package newDemo.java19_21.patternswitch;

/**
 * Formatter used by the pattern-switch demo to classify arbitrary Object values with switch patterns.
 *
 * Key methods:
 * - describe(): converts a value or domain result into presentation text.
 */
class ValueFormatter {
    private ValueFormatter() {
    }

    static String describe(Object value) {
        return switch (value) {
            case null -> "null value";
            case String text -> "String with length " + text.length();
            case Integer number -> "Integer doubled: " + number * 2;
            case Double number -> "Double rounded: " + Math.round(number);
            default -> "Other value: " + value;
        };
    }
}
