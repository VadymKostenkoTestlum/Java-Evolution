package newDemo.java19_21.patternswitch;

/**
 * Presentation demo for Java 21 pattern matching for switch. It shows type patterns, null handling, and sealed-domain handling via switch.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - typePatternsInSwitch(): shows switch cases matching by runtime type.
 * - sealedDomainWithSwitch(): shows exhaustive switch over a sealed payment domain.
 */
public class Java21PatternSwitchDemo {

    public static void main(String[] args) {
        typePatternsInSwitch();
        sealedDomainWithSwitch();
    }

    private static void typePatternsInSwitch() {
        System.out.println("=== 1. Type patterns in switch ===");

        Object[] values = {
                "hello java",
                11,
                19.5,
                null
        };

        for (Object value : values) {
            System.out.println(ValueFormatter.describe(value));
        }

        System.out.println();
    }

    private static void sealedDomainWithSwitch() {
        System.out.println("=== 2. Sealed domain + records + switch ===");

        PaymentResult[] results = {
                new PaymentSuccess("tx-1001", 125.50),
                new PaymentFailure("Card was declined"),
                new PaymentPending("Waiting for provider callback")
        };

        for (PaymentResult result : results) {
            System.out.println(PaymentResultFormatter.describe(result));
        }

        // Presentation point:
        // In Java 17 we handled sealed types with if + instanceof.
        // In Java 21 pattern switch makes this more declarative.
        System.out.println();
    }
}
