package newDemo.java19_21.recordpatterns;

/**
 * Small user model used in Optional or record-pattern demos. It carries user identity and profile data for the examples.
 *
 * Record components: String name; Address address.
 */
record User(String name, Address address) {
}
