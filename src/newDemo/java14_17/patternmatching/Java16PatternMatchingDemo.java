package newDemo.java14_17.patternmatching;

/**
 * Presentation demo for Java 16 pattern matching for instanceof. It compares manual casts with pattern variables and flow scoping.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - oldInstanceofAndCast(): shows old instanceof check followed by a manual cast.
 * - patternMatchingForInstanceof(): shows instanceof pattern variables.
 * - flowScoping(): shows where pattern variables are in scope.
 */
public class Java16PatternMatchingDemo {

    public static void main(String[] args) {
        oldInstanceofAndCast();
        patternMatchingForInstanceof();
        flowScoping();
    }

    private static void oldInstanceofAndCast() {
        System.out.println("=== 1. Before pattern matching: instanceof + cast ===");

        for (Object value : PatternSamples.values()) {
            if (value instanceof String) {
                String text = (String) value;
                System.out.println("String length: " + text.length());
            } else if (value instanceof Integer) {
                Integer number = (Integer) value;
                System.out.println("Integer doubled: " + number * 2);
            } else {
                System.out.println("Other value: " + value);
            }
        }

        System.out.println();
    }

    private static void patternMatchingForInstanceof() {
        System.out.println("=== 2. Java 16: pattern matching for instanceof ===");

        for (Object value : PatternSamples.values()) {
            if (value instanceof String text) {
                System.out.println("String length: " + text.length());
            } else if (value instanceof Integer number) {
                System.out.println("Integer doubled: " + number * 2);
            } else if (value instanceof UserProfile user) {
                System.out.println("User: " + user.displayName());
            } else {
                System.out.println("Other value: " + value);
            }
        }

        System.out.println();
    }

    private static void flowScoping() {
        System.out.println("=== 3. Flow scoping ===");

        Object maybeText = "Java 17 LTS";

        // The variable `text` exists only where the compiler knows that
        // maybeText is definitely a String.
        if (maybeText instanceof String text && text.length() > 5) {
            System.out.println("Long text: " + text.toUpperCase());
        }

        // text is not available here:
        // System.out.println(text); // does not compile

        // Presentation point:
        // Pattern matching is a first step toward the richer matching shown
        // later with pattern switch and primitive patterns.
        System.out.println();
    }
}
