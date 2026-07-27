package newDemo.java8.optional;

/**
 * Presentation demo for Java 8 Optional. It compares null-returning APIs with Optional-returning APIs and shows common Optional operations.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - beforeJava8NullChecks(): shows old null-check based API usage.
 * - java8OptionalPipeline(): shows Optional map and ifPresent usage.
 * - fallbackAndFiltering(): shows Optional fallback and filter operations.
 */
public class Java8OptionalDemo {

    public static void main(String[] args) {
        UserRepository repository = new UserRepository();

        beforeJava8NullChecks(repository);
        java8OptionalPipeline(repository);
        fallbackAndFiltering(repository);
    }

    private static void beforeJava8NullChecks(UserRepository repository) {
        System.out.println("=== 1. Before Java 8: null checks ===");

        User user = repository.findByIdOldStyle(42);

        if (user != null && user.getEmail() != null) {
            System.out.println("Email: " + user.getEmail().toLowerCase());
        } else {
            System.out.println("No email found");
        }

        System.out.println();
    }

    private static void java8OptionalPipeline(UserRepository repository) {
        System.out.println("=== 2. Java 8: Optional return type ===");

        repository.findById(42)
                .map(User::getEmail)
                .map(String::toLowerCase)
                .ifPresent(email -> System.out.println("Email: " + email));

        // Presentation point:
        // Optional makes absence part of the API contract.
        System.out.println();
    }

    private static void fallbackAndFiltering(UserRepository repository) {
        System.out.println("=== 3. Fallback and filtering ===");

        String displayName = repository.findById(100)
                .map(User::getDisplayName)
                .orElse("Guest");

        System.out.println("Display name: " + displayName);

        repository.findById(42)
                .filter(User::isActive)
                .ifPresent(user -> System.out.println(user.getDisplayName() + " is active"));

        // Presentation point:
        // Optional is useful as a return type.
        // Avoid automatically putting Optional into fields, DTOs, or parameters.
        System.out.println();
    }

}
