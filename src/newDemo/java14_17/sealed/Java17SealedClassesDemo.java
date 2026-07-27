package newDemo.java14_17.sealed;

/**
 * Presentation demo for Java 17 sealed classes. It models payment results as a closed hierarchy and explains extension rules.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - closedPaymentDomain(): prints all permitted payment-result variants.
 * - explainExtensionRules(): explains final, sealed, and non-sealed inheritance rules.
 */
public class Java17SealedClassesDemo {

    public static void main(String[] args) {
        closedPaymentDomain();
        explainExtensionRules();
    }

    private static void closedPaymentDomain() {
        System.out.println("=== 1. Closed domain with sealed interface ===");

        PaymentResult[] results = {
                new PaymentSuccess("tx-1001", 125.50),
                new PaymentFailure("Card was declined"),
                new PaymentPending("Waiting for provider callback")
        };

        for (PaymentResult result : results) {
            System.out.println(PaymentResultFormatter.describe(result));
        }

        System.out.println();
    }

    private static void explainExtensionRules() {
        System.out.println("=== 2. Extension rules ===");
        System.out.println("final: nobody can extend it.");
        System.out.println("sealed: only explicitly permitted types can extend it.");
        System.out.println("non-sealed: the hierarchy becomes open again from that point.");

        // Presentation point:
        // Sealed classes are excellent for payment results, order states,
        // commands, events, AST nodes, and other closed domains.
        System.out.println();
    }
}
