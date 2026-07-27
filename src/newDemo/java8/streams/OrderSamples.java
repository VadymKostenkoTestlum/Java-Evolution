package newDemo.java8.streams;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

/**
 * Sample-data factory for the Streams demo. It keeps demo data separate from the presentation scenario.
 *
 * Key methods:
 * - sampleOrders(): returns stable sample orders for the demo.
 */
public class OrderSamples {
    private OrderSamples() {
    }

    static List<Order> sampleOrders() {
        return Arrays.asList(
                new Order(1, "Ada", Status.COMPLETED, 1_500.00, LocalDate.of(2026, 1, 10)),
                new Order(2, "Bob", Status.NEW, 300.00, LocalDate.of(2026, 1, 11)),
                new Order(3, "Ada", Status.COMPLETED, 2_200.00, LocalDate.of(2026, 1, 12)),
                new Order(4, "Diana", Status.CANCELLED, 900.00, LocalDate.of(2026, 1, 13)),
                new Order(5, "Grace", Status.COMPLETED, 1_750.00, LocalDate.of(2026, 1, 14))
        );
    }
}
