/**
 * Compact source-file demo for Java 22-25 compact source files. It contains a top-level main method and shows the reduced ceremony for tiny Java programs.
 */
void main() {
    System.out.println("Compact source file demo");
    System.out.println("No explicit class declaration is needed here.");
    System.out.println("This is useful for learning, docs, and tiny examples.");

    var topic = "Java 22-25 bridge section";
    System.out.println("Topic: " + topic);

    // Presentation point:
    // This lowers ceremony for small programs.
    // Large applications still use normal packages, classes, Maven, Gradle, and IDEs.
}
