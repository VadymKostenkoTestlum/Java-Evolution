package newDemo.java8.streams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * Presentation demo for Java 8 Streams API. It compares old manual collection processing with stream pipelines and aggregation.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - beforeJava8ManualLoop(): shows manual collection processing before Streams.
 * - java8StreamPipeline(): shows the same logic as a Java 8 stream pipeline.
 * - groupingAndAggregation(): groups completed orders and aggregates totals with Collectors.
 */
public class Java8StreamsDemo {

    public static void main(String[] args) {
        List<Order> orders = OrderSamples.sampleOrders();

        beforeJava8ManualLoop(orders);
        java8StreamPipeline(orders);
        groupingAndAggregation(orders);
    }

    private static void beforeJava8ManualLoop(List<Order> orders) {
        System.out.println("=== 1. Before Java 8: manual iteration ===");

        List<String> customerNames = new ArrayList<String>();

        for (Order order : orders) {
            if (order.getStatus() == Status.COMPLETED && order.getTotal() > 1_000) {
                customerNames.add(order.getCustomerName().toUpperCase(Locale.ROOT));
            }
        }

        customerNames.sort(new Comparator<String>() {
            @Override
            public int compare(String left, String right) {
                return left.compareTo(right);
            }
        });

        System.out.println(customerNames);
        System.out.println();
    }

    private static void java8StreamPipeline(List<Order> orders) {
        System.out.println("=== 2. Java 8: stream pipeline ===");

        // Pipeline steps:
        // 1. filter completed orders,
        // 2. filter expensive orders,
        // 3. transform orders into customer names,
        // 4. sort names,
        // 5. collect into a List.
        List<String> customerNames = orders.stream()
                .filter(order -> order.getStatus() == Status.COMPLETED)
                .filter(order -> order.getTotal() > 1_000)
                .map(order -> order.getCustomerName().toUpperCase(Locale.ROOT))
                .sorted()
                .collect(Collectors.toList());

        System.out.println(customerNames);

        // Presentation point:
        // Lambdas become useful here: filter needs a Predicate, map needs a Function.
        System.out.println();
    }

    private static void groupingAndAggregation(List<Order> orders) {
        System.out.println("=== 3. Grouping and aggregation ===");

        Map<String, Double> completedTotalByCustomer = orders.stream()
                .filter(order -> order.getStatus() == Status.COMPLETED)
                .collect(Collectors.groupingBy(
                        Order::getCustomerName,
                        TreeMap::new,
                        Collectors.summingDouble(Order::getTotal)
                ));

        completedTotalByCustomer.forEach((customer, total) ->
                System.out.printf(Locale.US, "%s -> %.2f%n", customer, total));

        // Presentation point:
        // Streams are excellent for collection transformations.
        // A normal loop can still be clearer for complex procedural logic.
        System.out.println();
    }

}
