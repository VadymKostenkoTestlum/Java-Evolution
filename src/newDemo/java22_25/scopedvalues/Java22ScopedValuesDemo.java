package newDemo.java22_25.scopedvalues;

/**
 * Presentation demo for scoped values. It shows request context outside, inside, and after a lexical scope.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - outsideScope(): prints scoped-value state before any binding exists.
 * - insideScope(): binds request context and runs the pipeline inside the scope.
 * - afterScope(): prints scoped-value state after leaving the lexical scope.
 */
public class Java22ScopedValuesDemo {

    public static void main(String[] args) {
        outsideScope();
        insideScope();
        afterScope();
    }

    private static void outsideScope() {
        System.out.println("=== 1. Outside the scope ===");
        System.out.println("REQUEST_ID is bound: " + RequestContext.isRequestIdBound());
        System.out.println();
    }

    private static void insideScope() {
        System.out.println("=== 2. Bind request context for a lexical scope ===");

        RequestContext.where("req-2026-001", "user-11")
                .run(RequestPipeline::handleRequest);

        System.out.println();
    }

    private static void afterScope() {
        System.out.println("=== 3. After the scope ===");
        System.out.println("REQUEST_ID is bound: " + RequestContext.isRequestIdBound());

        // Presentation point:
        // The values are available only inside the scope.
        // This avoids the common ThreadLocal pattern of set/use/finally-remove.
        System.out.println();
    }
}
