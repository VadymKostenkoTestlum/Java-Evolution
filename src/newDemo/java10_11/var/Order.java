package newDemo.java10_11.var;

import java.math.BigDecimal;

/**
 * Small order model used by the Streams demo. It keeps order id, customer name, status, total amount, and creation date.
 *
 * Key methods:
 * - getId(): returns the id field.
 * - getTotal(): returns the total field.
 * - toString(): returns readable demo output.
 */
class Order {
    private final String id;
    private final BigDecimal total;

    Order(String id, BigDecimal total) {
        this.id = id;
        this.total = total;
    }

    String getId() {
        return id;
    }

    BigDecimal getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return id + "=" + total;
    }
}
