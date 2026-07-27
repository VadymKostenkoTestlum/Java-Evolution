import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Small Java 11 single-file source-code launch demo. It is intentionally package-less so it can be run directly with java path/to/file.java.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 */
public class SingleFileDemo {

    public static void main(String[] args) {
        System.out.println("Java 11 single-file source-code launch");

        LocalDate java26Date = LocalDate.of(2026, 3, 17);
        String formatted = java26Date.format(DateTimeFormatter.ISO_LOCAL_DATE);

        System.out.println("Example date: " + formatted);
        System.out.println("Run directly with:");
        System.out.println("jenv exec java src/newDemo/java10_11/singlefile/SingleFileDemo.java");

        // Presentation point:
        // This is useful for tiny examples.
        // Real applications still usually use Maven, Gradle, or an IDE.
    }
}
