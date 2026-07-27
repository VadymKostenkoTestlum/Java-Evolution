package newDemo.java14_17.records;

import java.util.Objects;

/**
 * Traditional immutable DTO used to show the boilerplate that records reduce.
 *
 * Key methods:
 * - getId(): returns the id field.
 * - getName(): returns the name field.
 * - equals(): compares value equality.
 * - hashCode(): returns hash code consistent with equals.
 * - toString(): returns readable demo output.
 */
final class OldUserDto {
    private final long id;
    private final String name;

    OldUserDto(long id, String name) {
        this.id = id;
        this.name = name;
    }

    long getId() {
        return id;
    }

    String getName() {
        return name;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OldUserDto)) {
            return false;
        }
        OldUserDto that = (OldUserDto) other;
        return id == that.id && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public String toString() {
        return "OldUserDto{id=" + id + ", name='" + name + "'}";
    }
}
