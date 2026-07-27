package newDemo.java19_21.patternswitch;

/**
 * Payment result record representing a failed payment.
 *
 * Record components: String reason.
 */
record PaymentFailure(String reason) implements PaymentResult {
}
