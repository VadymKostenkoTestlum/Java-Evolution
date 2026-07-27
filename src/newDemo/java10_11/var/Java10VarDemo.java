package newDemo.java10_11.var;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Presentation demo for Java 10 var. It shows where local-variable type inference reduces noise and where explicit types remain clearer.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - explicitTypeVsVar(): compares explicit generic local-variable type with var.
 * - goodVarUseCases(): shows var where the right-hand side makes the type obvious.
 * - whenExplicitTypeIsClearer(): shows that explicit domain types can improve readability.
 * - varLimits(): documents local-variable inference limits with non-compiling examples in comments.
 * - calculateRiskScore(): returns a sample RiskScore for readability comparison.
 */
public class Java10VarDemo {

    public static void main(String[] args) {
        explicitTypeVsVar();
        goodVarUseCases();
        whenExplicitTypeIsClearer();
        varLimits();
    }

    private static void explicitTypeVsVar() {
        System.out.println("=== 1. Explicit type vs var ===");

        Map<String, List<Order>> explicitOrdersByCustomer = OrderSamples.ordersByCustomer();
        System.out.println("Explicit type value: " + explicitOrdersByCustomer);

        // Java 10: the compiler infers Map<String, List<Order>> from the method return type.
        // This is still statically typed Java.
        var inferredOrdersByCustomer = OrderSamples.ordersByCustomer();
        System.out.println("Inferred type value: " + inferredOrdersByCustomer);
        System.out.println();
    }

    private static void goodVarUseCases() {
        System.out.println("=== 2. Good var use cases ===");

        // The type is obvious from the right-hand side.
        var names = new ArrayList<String>();
        names.add("Ada");
        names.add("Grace");

        var formatter = DateTimeFormatter.ISO_LOCAL_DATE;
        var java26Date = LocalDate.of(2026, 3, 17);
        var total = BigDecimal.valueOf(1250.75);

        System.out.println("Names: " + names);
        System.out.println("Formatted date: " + formatter.format(java26Date));
        System.out.println("Total: " + total);
        System.out.println();
    }

    private static void whenExplicitTypeIsClearer() {
        System.out.println("=== 3. When explicit type is clearer ===");

        // This compiles, but "result" hides the domain meaning.
        var result = calculateRiskScore();
        System.out.println("var result: " + result);

        // Here the type carries useful domain information.
        RiskScore riskScore = calculateRiskScore();
        System.out.println("explicit RiskScore: " + riskScore);
        System.out.println();
    }

    private static void varLimits() {
        System.out.println("=== 4. var limits ===");

        var message = "Hello from Java 10";
        System.out.println(message);

        // var missingInitializer; // does not compile
        // var nullable = null;    // does not compile
        // message = 42;           // does not compile, message is String

        // Presentation point:
        // var is local-variable type inference, not dynamic typing.
        // It cannot be used for fields, method parameters, or return types.
        System.out.println();
    }

    private static RiskScore calculateRiskScore() {
        return new RiskScore("LOW", 12);
    }
}
