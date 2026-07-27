package newDemo.java14_17.sealed;

/**
 * Formatter/helper that converts payment results into readable text for sealed or pattern-switch demos.
 *
 * Key methods:
 * - describe(): converts a value or domain result into presentation text.
 */
class PaymentResultFormatter {
    private PaymentResultFormatter() {
    }

    static String describe(PaymentResult result) {
        // Java 17 has pattern matching for instanceof as final.
        // Pattern matching for switch becomes final later in Java 21.
        if (result instanceof PaymentSuccess success) {
            return "Payment succeeded: " + success.transactionId() + ", amount=" + success.amount();
        }
        if (result instanceof PaymentFailure failure) {
            return "Payment failed: " + failure.reason();
        }
        if (result instanceof PaymentPending pending) {
            return "Payment pending: " + pending.message();
        }
        throw new IllegalStateException("Unknown payment result: " + result);
    }
}
