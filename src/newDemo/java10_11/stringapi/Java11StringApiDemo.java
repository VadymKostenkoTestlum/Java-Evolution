package newDemo.java10_11.stringapi;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Presentation demo for Java 11 String API improvements. It shows isBlank, strip, lines, and repeat.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - isBlank(): demonstrates String.isBlank.
 * - stripVsTrim(): compares Unicode-aware strip with old trim.
 * - lines(): splits multiline text into a stream of lines.
 * - repeat(): demonstrates String.repeat.
 */
public class Java11StringApiDemo {

    public static void main(String[] args) {
        isBlank();
        stripVsTrim();
        lines();
        repeat();
    }

    private static void isBlank() {
        System.out.println("=== 1. isBlank() ===");

        String onlyWhitespace = " \t\n ";

        System.out.println("isEmpty(): " + onlyWhitespace.isEmpty());
        System.out.println("isBlank(): " + onlyWhitespace.isBlank());
        System.out.println();
    }

    private static void stripVsTrim() {
        System.out.println("=== 2. strip() vs trim() ===");

        // \u2003 is an em space. trim() does not remove it, strip() does.
        String textWithUnicodeSpaces = "\u2003Java 11\u2003";

        System.out.println("Original length: " + textWithUnicodeSpaces.length());
        System.out.println("trim() length:   " + textWithUnicodeSpaces.trim().length());
        System.out.println("strip() length:  " + textWithUnicodeSpaces.strip().length());
        System.out.println("strip() value:   [" + textWithUnicodeSpaces.strip() + "]");
        System.out.println();
    }

    private static void lines() {
        System.out.println("=== 3. lines() ===");

        String csv = "name,role\nAda,developer\nGrace,architect\n";

        List<String> dataLines = csv.lines()
                .skip(1)
                .collect(Collectors.toList());

        dataLines.forEach(line -> System.out.println("Data line: " + line));
        System.out.println();
    }

    private static void repeat() {
        System.out.println("=== 4. repeat() ===");

        String separator = "-".repeat(30);

        System.out.println(separator);
        System.out.println("Java 11 String API");
        System.out.println(separator);

        // Presentation point:
        // Java 11 also improved small, everyday APIs.
        System.out.println();
    }
}
