package newDemo.java22_25.unnamed;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Presentation demo for unnamed variables and patterns. It shows intentionally ignored catch, lambda, and pattern values.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - unnamedCatchParameter(): shows an intentionally ignored catch parameter.
 * - unnamedLambdaParameter(): shows an intentionally ignored lambda parameter.
 * - unnamedPatternComponent(): shows an intentionally ignored record-pattern component.
 */
public class Java22UnnamedVariablesDemo {

    public static void main(String[] args) {
        unnamedCatchParameter();
        unnamedLambdaParameter();
        unnamedPatternComponent();
    }

    private static void unnamedCatchParameter() {
        System.out.println("=== 1. Unnamed catch parameter ===");

        try {
            Integer.parseInt("not-a-number");
        } catch (NumberFormatException _) {
            // The exception type matters, but the exception object is intentionally unused.
            System.out.println("Invalid number, details intentionally ignored");
        }

        System.out.println();
    }

    private static void unnamedLambdaParameter() {
        System.out.println("=== 2. Unnamed lambda parameter ===");

        Map<String, Integer> attemptsByUser = new LinkedHashMap<String, Integer>();
        attemptsByUser.put("Ada", 2);
        attemptsByUser.put("Grace", 1);

        // We do not need the key, only the current value.
        attemptsByUser.replaceAll((_, attempts) -> attempts + 1);

        System.out.println("Attempts after increment: " + attemptsByUser);
        System.out.println();
    }

    private static void unnamedPatternComponent() {
        System.out.println("=== 3. Unnamed pattern component ===");

        Object event = new OrderPaid("order-1001", "user-42", 125.50);

        // We intentionally ignore userId with `_`.
        if (event instanceof OrderPaid(String orderId, _, double amount)) {
            System.out.println("Order " + orderId + " was paid, amount=" + amount);
        }

        // Presentation point:
        // `_` communicates intent: this value exists structurally, but we do not use it.
        System.out.println();
    }
}
