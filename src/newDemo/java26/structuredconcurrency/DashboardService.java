package newDemo.java26.structuredconcurrency;

import java.util.List;
import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.StructuredTaskScope.Joiner;

/**
 * Service that owns the StructuredTaskScope and forks related dashboard subtasks.
 *
 * Key methods:
 * - loadDashboard(): opens a StructuredTaskScope, forks related tasks, and joins their results.
 */
class DashboardService {
    private final UserClient userClient;
    private final AccountClient accountClient;
    private final RecommendationClient recommendationClient;

    DashboardService(
            UserClient userClient,
            AccountClient accountClient,
            RecommendationClient recommendationClient
    ) {
        this.userClient = userClient;
        this.accountClient = accountClient;
        this.recommendationClient = recommendationClient;
    }

    List<String> loadDashboard(int userId, boolean failRecommendation) throws InterruptedException {
        try (var scope = StructuredTaskScope.open(Joiner.<String>allSuccessfulOrThrow())) {
            scope.fork(() -> userClient.fetchUserName(userId));
            scope.fork(() -> accountClient.fetchAccountStatus(userId));
            scope.fork(() -> recommendationClient.fetchRecommendation(userId, failRecommendation));

            // Java 26 API shape:
            // allSuccessfulOrThrow() returns List<T> from scope.join().
            return scope.join();
        }
    }
}
