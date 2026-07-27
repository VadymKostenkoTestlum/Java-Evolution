package newDemo.java22_25.unnamed;

/**
 * Record event used by the unnamed-pattern demo. The demo intentionally ignores one component with underscore.
 *
 * Record components: String orderId; String userId; double amount.
 */
record OrderPaid(String orderId, String userId, double amount) {
}
