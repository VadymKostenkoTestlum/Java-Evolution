package newDemo.java19_21.patternswitch;

/**
 * Payment result record representing a pending payment.
 *
 * Record components: String message.
 */
record PaymentPending(String message) implements PaymentResult {
}
