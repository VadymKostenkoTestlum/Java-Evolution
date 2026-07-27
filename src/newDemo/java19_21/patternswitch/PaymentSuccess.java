package newDemo.java19_21.patternswitch;

/**
 * Payment result record representing a successful payment.
 *
 * Record components: String transactionId; double amount.
 */
record PaymentSuccess(String transactionId, double amount) implements PaymentResult {
}
