package newDemo.java14_17.records;

import java.math.BigDecimal;

/**
 * Record with compact constructor validation. It demonstrates that records can still enforce invariants.
 *
 * Record components: String currency; BigDecimal amount.
 */
record Money(String currency, BigDecimal amount) {
    Money {
        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("currency is required");
        }
        if (amount == null) {
            throw new IllegalArgumentException("amount is required");
        }
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("amount cannot be negative");
        }
    }
}
