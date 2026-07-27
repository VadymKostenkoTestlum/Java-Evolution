package newDemo.java19_21.sequencedcollections;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.SequencedCollection;
import java.util.SequencedMap;
import java.util.SequencedSet;

/**
 * Presentation demo for Java 21 sequenced collections. It shows first, last, and reversed operations across ordered collection types.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - sequencedCollection(): shows first, last, and reversed on SequencedCollection.
 * - sequencedSet(): shows ordered set operations through SequencedSet.
 * - sequencedMap(): shows firstEntry, lastEntry, and reversed on SequencedMap.
 */
public class Java21SequencedCollectionsDemo {

    public static void main(String[] args) {
        sequencedCollection();
        sequencedSet();
        sequencedMap();
    }

    private static void sequencedCollection() {
        System.out.println("=== 1. SequencedCollection ===");

        SequencedCollection<String> names = new ArrayList<String>();
        names.add("Ada");
        names.add("Grace");
        names.add("James");

        System.out.println("Names:    " + names);
        System.out.println("First:    " + names.getFirst());
        System.out.println("Last:     " + names.getLast());
        System.out.println("Reversed: " + names.reversed());
        System.out.println();
    }

    private static void sequencedSet() {
        System.out.println("=== 2. SequencedSet ===");

        SequencedSet<String> technologies = new LinkedHashSet<String>();
        technologies.add("JVM");
        technologies.add("Spring");
        technologies.add("Kafka");

        System.out.println("Technologies: " + technologies);
        System.out.println("First:        " + technologies.getFirst());
        System.out.println("Last:         " + technologies.getLast());
        System.out.println("Reversed:     " + technologies.reversed());
        System.out.println();
    }

    private static void sequencedMap() {
        System.out.println("=== 3. SequencedMap ===");

        SequencedMap<Integer, String> releases = new LinkedHashMap<Integer, String>();
        releases.put(8, "Lambdas and Streams");
        releases.put(17, "Modern Java LTS");
        releases.put(21, "Virtual Threads LTS");

        System.out.println("First entry: " + releases.firstEntry());
        System.out.println("Last entry:  " + releases.lastEntry());
        System.out.println("Reversed:    " + releases.reversed());

        // Presentation point:
        // Before Java 21, ordered collections did not share one common API for
        // first/last/reversed operations.
        System.out.println();
    }
}
