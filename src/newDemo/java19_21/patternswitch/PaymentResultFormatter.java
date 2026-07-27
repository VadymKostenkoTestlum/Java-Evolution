package newDemo.java19_21.patternswitch;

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
        return switch (result) {
            case PaymentSuccess success ->
                    "Payment succeeded: " + success.transactionId() + ", amount=" + success.amount();
            case PaymentFailure failure ->
                    "Payment failed: " + failure.reason();
            case PaymentPending pending ->
                    "Payment pending: " + pending.message();
        };
    }
}
