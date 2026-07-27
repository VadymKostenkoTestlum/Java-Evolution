package newDemo.java14_17.sealed;

/**
 * Payment result record representing a successful payment.
 *
 * Record components: String transactionId; double amount.
 */
record PaymentSuccess(String transactionId, double amount) implements PaymentResult {
}
