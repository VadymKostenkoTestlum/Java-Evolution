package newDemo.java19_21.recordpatterns;

/**
 * Formatter that demonstrates record patterns inside switch expressions.
 *
 * Key methods:
 * - describe(): converts a value or domain result into presentation text.
 */
class EventFormatter {
    private EventFormatter() {
    }

    static String describe(Object event) {
        return switch (event) {
            case UserCreated(User(String name, Address(String city, String country))) ->
                    "Created user " + name + " from " + city + ", " + country;
            case UserDeleted(long id) ->
                    "Deleted user with id " + id;
            default ->
                    "Unknown event: " + event;
        };
    }
}
