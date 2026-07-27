package newDemo.java26.primitivepatterns;

/**
 * Presentation demo for JEP 530 primitive patterns. It classifies primitive measurements and boxed Object values.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - classifyMeasurements(): prints primitive-pattern classification for several double values.
 * - classifyBoxedValues(): prints pattern-switch classification for boxed Object values.
 */
public class Java26PrimitivePatternsDemo {

    public static void main(String[] args) {
        classifyMeasurements();
        classifyBoxedValues();
    }

    private static void classifyMeasurements() {
        System.out.println("=== JEP 530: primitive patterns in switch ===");

        double[] measurements = {
                42.0,
                42.5,
                -3.0,
                1_000_000_000_000.0,
                Double.NaN
        };

        for (double measurement : measurements) {
            System.out.println(measurement + " -> " + MeasurementClassifier.classify(measurement));
        }

        System.out.println();
    }

    private static void classifyBoxedValues() {
        System.out.println("=== Pattern switch with boxed Object input ===");

        Object[] values = {10, 10L, 10.5, "10", null};

        for (Object value : values) {
            System.out.println(value + " -> " + ValueClassifier.describe(value));
        }

        // Presentation point:
        // Java 26 makes pattern matching more complete by including primitive values.
        System.out.println();
    }
}
