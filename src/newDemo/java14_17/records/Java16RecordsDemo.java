package newDemo.java14_17.records;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * Presentation demo for Java 16 records. It compares old DTO boilerplate with records, validation, and value-based map keys.
 *
 * Key methods:
 * - main(): entry point that runs the demo sections in presentation order.
 * - oldImmutableDto(): shows traditional immutable DTO boilerplate.
 * - recordDataCarrier(): shows a record as a concise immutable data carrier.
 * - compactConstructorValidation(): shows validation inside a compact record constructor.
 * - recordAsMapKey(): shows generated equals/hashCode working for map lookup.
 */
public class Java16RecordsDemo {

    public static void main(String[] args) {
        oldImmutableDto();
        recordDataCarrier();
        compactConstructorValidation();
        recordAsMapKey();
    }

    private static void oldImmutableDto() {
        System.out.println("=== 1. Before records: immutable DTO boilerplate ===");

        OldUserDto oldUser = new OldUserDto(11, "Ada Lovelace");

        System.out.println(oldUser);
        System.out.println("Name through getter: " + oldUser.getName());
        System.out.println();
    }

    private static void recordDataCarrier() {
        System.out.println("=== 2. Java 16: record as data carrier ===");

        UserDto user = new UserDto(11, "Ada Lovelace");
        UserDto sameUser = new UserDto(11, "Ada Lovelace");

        System.out.println(user);
        System.out.println("Name through accessor: " + user.name());
        System.out.println("Generated equals(): " + user.equals(sameUser));
        System.out.println();
    }

    private static void compactConstructorValidation() {
        System.out.println("=== 3. Compact constructor validation ===");

        Money price = new Money("USD", BigDecimal.valueOf(19.99));
        System.out.println(price);

        try {
            new Money("USD", BigDecimal.valueOf(-10));
        } catch (IllegalArgumentException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }

        System.out.println();
    }

    private static void recordAsMapKey() {
        System.out.println("=== 4. Record as Map key ===");

        UserDto user = new UserDto(11, "Ada Lovelace");
        UserDto sameUser = new UserDto(11, "Ada Lovelace");

        Map<UserDto, String> roles = new HashMap<UserDto, String>();
        roles.put(user, "admin");

        System.out.println("Role lookup with equal record: " + roles.get(sameUser));

        // Presentation point:
        // A record communicates that the type mainly carries immutable data.
        System.out.println();
    }
}
