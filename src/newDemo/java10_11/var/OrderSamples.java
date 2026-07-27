package newDemo.java10_11.var;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Sample-data factory for the Streams demo. It keeps demo data separate from the presentation scenario.
 */
class OrderSamples {
    private OrderSamples() {
    }

    static Map<String, List<Order>> ordersByCustomer() {
        Map<String, List<Order>> orders = new LinkedHashMap<String, List<Order>>();

        List<Order> adaOrders = new ArrayList<Order>();
        adaOrders.add(new Order("A-100", BigDecimal.valueOf(250)));
        adaOrders.add(new Order("A-101", BigDecimal.valueOf(1_000)));

        List<Order> graceOrders = new ArrayList<Order>();
        graceOrders.add(new Order("G-200", BigDecimal.valueOf(500)));

        orders.put("Ada", adaOrders);
        orders.put("Grace", graceOrders);

        return orders;
    }
}
