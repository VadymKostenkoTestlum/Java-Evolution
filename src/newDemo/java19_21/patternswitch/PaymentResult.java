package newDemo.java19_21.patternswitch;

/**
 * Sealed payment-result root type. It restricts valid implementations to the explicitly permitted result records.
 *
 * Implementations/records use this interface as the shared demo contract.
 */
sealed interface PaymentResult
        permits PaymentSuccess, PaymentFailure, PaymentPending {
}
