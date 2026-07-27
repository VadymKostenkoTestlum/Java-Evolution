package newDemo.java14_17.sealed;

/**
 * Payment result record representing a pending payment.
 *
 * Record components: String message.
 */
record PaymentPending(String message) implements PaymentResult {
}
