package newDemo.java19_21.recordpatterns;

/**
 * Presentation demo for Java 21 record patterns. It shows direct record deconstruction, nested patterns, and record patterns in switch.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - beforeRecordPatterns(): shows record access before record deconstruction patterns.
 * - recordPatternInInstanceof(): shows direct deconstruction in instanceof.
 * - nestedRecordPatterns(): shows deconstruction of nested records.
 * - recordPatternsInSwitch(): shows record patterns inside switch cases.
 */
public class Java21RecordPatternsDemo {

    public static void main(String[] args) {
        beforeRecordPatterns();
        recordPatternInInstanceof();
        nestedRecordPatterns();
        recordPatternsInSwitch();
    }

    private static void beforeRecordPatterns() {
        System.out.println("=== 1. Before record patterns: check and then access ===");

        Object point = new Point(10, 20);

        if (point instanceof Point p) {
            int x = p.x();
            int y = p.y();
            System.out.println("Point old style: x=" + x + ", y=" + y);
        }

        System.out.println();
    }

    private static void recordPatternInInstanceof() {
        System.out.println("=== 2. Java 21: record pattern in instanceof ===");

        Object point = new Point(10, 20);

        if (point instanceof Point(int x, int y)) {
            System.out.println("Point record pattern: x=" + x + ", y=" + y);
        }

        System.out.println();
    }

    private static void nestedRecordPatterns() {
        System.out.println("=== 3. Nested record patterns ===");

        Object user = new User("Ada", new Address("Helsinki", "Finland"));

        if (user instanceof User(String name, Address(String city, String country))) {
            System.out.println(name + " lives in " + city + ", " + country);
        }

        System.out.println();
    }

    private static void recordPatternsInSwitch() {
        System.out.println("=== 4. Record patterns in switch ===");

        Object[] events = {
                new UserCreated(new User("Grace", new Address("New York", "USA"))),
                new UserDeleted(11),
                "not an event"
        };

        for (Object event : events) {
            System.out.println(EventFormatter.describe(event));
        }

        // Presentation point:
        // Record patterns connect records with pattern matching.
        System.out.println();
    }
}
