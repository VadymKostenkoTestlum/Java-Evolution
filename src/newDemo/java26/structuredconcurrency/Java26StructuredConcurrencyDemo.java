package newDemo.java26.structuredconcurrency;

import java.util.List;
import java.util.concurrent.StructuredTaskScope;

/**
 * Presentation demo for JEP 525 Structured Concurrency. It shows success and failure paths for a dashboard fan-out operation.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - successPath(): runs structured concurrency when all subtasks succeed.
 * - failurePath(): runs structured concurrency when one subtask fails.
 */
public class Java26StructuredConcurrencyDemo {

    public static void main(String[] args) throws InterruptedException {
        DashboardService dashboardService = new DashboardService(
                new UserClient(),
                new AccountClient(),
                new RecommendationClient()
        );

        successPath(dashboardService);
        failurePath(dashboardService);
    }

    private static void successPath(DashboardService dashboardService) throws InterruptedException {
        System.out.println("=== JEP 525: Structured Concurrency ===");

        List<String> results = dashboardService.loadDashboard(11, false);

        System.out.println("All subtasks completed:");
        results.forEach(result -> System.out.println("- " + result));
        System.out.println();
    }

    private static void failurePath(DashboardService dashboardService) throws InterruptedException {
        System.out.println("=== Failure path: one subtask fails ===");

        try {
            dashboardService.loadDashboard(11, true);
        } catch (StructuredTaskScope.FailedException e) {
            System.out.println("The whole operation failed because a subtask failed.");
            System.out.println("Cause: " + e.getCause());
        }

        // Presentation point:
        // Virtual threads answer how to run many tasks cheaply.
        // Structured concurrency answers how to manage their lifecycle.
        System.out.println();
    }
}
