package newDemo.java8.streams;

import java.time.LocalDate;

/**
 * Small order model used by the Streams demo. It keeps order id, customer name, status, total amount, and creation date.
 *
 * Key methods:
 * - getId(): returns the id field.
 * - getCustomerName(): returns the customer name.
 * - getStatus(): returns the order status.
 * - getTotal(): returns the total field.
 * - getCreatedAt(): returns the order creation date.
 */
public class Order {
    private final int id;
    private final String customerName;
    private final Status status;
    private final double total;
    private final LocalDate createdAt;

    Order(int id, String customerName, Status status, double total, LocalDate createdAt) {
        this.id = id;
        this.customerName = customerName;
        this.status = status;
        this.total = total;
        this.createdAt = createdAt;
    }

    int getId() {
        return id;
    }

    String getCustomerName() {
        return customerName;
    }

    Status getStatus() {
        return status;
    }

    double getTotal() {
        return total;
    }

    LocalDate getCreatedAt() {
        return createdAt;
    }
}
