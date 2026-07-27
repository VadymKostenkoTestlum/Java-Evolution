package newDemo.java14_17.sealed;

/**
 * Payment result record representing a failed payment.
 *
 * Record components: String reason.
 */
record PaymentFailure(String reason) implements PaymentResult {
}
