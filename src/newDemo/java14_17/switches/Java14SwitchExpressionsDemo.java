package newDemo.java14_17.switches;

import sun.reflect.ReflectionFactory;

/**
 * Presentation demo for Java 14 switch expressions. It compares old switch statements with modern switch expressions, yield, and enum exhaustiveness.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - oldSwitchStatement(): shows old switch statement style with mutable result and break.
 * - modernSwitchExpression(): shows switch returning a value directly.
 * - multiLineBranchWithYield(): shows yield in a multi-statement switch branch.
 * - enumExhaustiveness(): shows enum switch coverage without a default branch.
 * - nextAction(): maps order status to the next business action.
 */
public class Java14SwitchExpressionsDemo {

    public static void main(String[] args) {
        oldSwitchStatement();
        modernSwitchExpression();
        multiLineBranchWithYield();
        enumExhaustiveness();
    }

    private static void oldSwitchStatement() {
        System.out.println("=== 1. Before modern switch: statement + mutation ===");

        OrderStatus status = OrderStatus.PAID;
        String label;

        switch (status) {
            case NEW:
                label = "New order";
                break;
            case PAID:
                label = "Paid order";
                break;
            case SHIPPED:
                label = "Shipped order";
                break;
            case CANCELLED:
                label = "Cancelled order";
                break;
            default:
                label = "Unknown order";
        }

        System.out.println(label);
        System.out.println();
    }

    private static void modernSwitchExpression() {
        System.out.println("=== 2. Java 14: switch as an expression ===");

        OrderStatus status = OrderStatus.PAID;

        // The switch returns a value directly.
        // The arrow syntax also avoids accidental fall-through.
        String label = switch (status) {
            case NEW -> "New order";
            case PAID -> "Paid order";
            case SHIPPED -> "Shipped order";
            case CANCELLED -> "Cancelled order";
        };

        System.out.println(label);
        System.out.println();
    }

    private static void multiLineBranchWithYield() {
        System.out.println("=== 3. Multi-line branch with yield ===");
        OrderStatus status = OrderStatus.PAID;

        String message = switch (status) {
            case NEW -> "Ask customer to pay.";
            case PAID -> {
                System.out.println("Audit: payment was already received");
                yield "Prepare package.";
            }
            case SHIPPED -> "Track delivery.";
            case CANCELLED -> "Archive order.";
        };

        System.out.println(message);
        System.out.println();
    }

    private static void enumExhaustiveness() {
        System.out.println("=== 4. Enum exhaustiveness ===");

        for (OrderStatus status : OrderStatus.values()) {
            System.out.println(status + " -> " + nextAction(status));
        }

        // Presentation point:
        // With enum exhaustiveness, if all constants are covered,
        // a default branch is not required.
        System.out.println();
    }

    private static String nextAction(OrderStatus status) {
        return switch (status) {
            case NEW -> "Ask customer to pay";
            case PAID -> "Prepare package";
            case SHIPPED -> "Track delivery";
            case CANCELLED -> "Archive order";
        };
    }
}
