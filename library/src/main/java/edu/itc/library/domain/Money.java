package edu.itc.library.domain;

import jakarta.persistence.Embeddable;
import java.math.BigDecimal;

@Embeddable
public record Money(BigDecimal amount, String currency) {
    public static final Money ZERO = Money.of("0.00");

    public static Money of(String amount) {
        return new Money(new BigDecimal(amount), "EUR");
    }

    public Money add(Money other) {
        requireSameCurrency(this, other);
        return new Money(amount.add(other.amount), currency);
    }

    public Money times(long factor) {
        return new Money(amount.multiply(BigDecimal.valueOf(factor)), currency);
    }

    public boolean isPositive() {
        return amount.signum() > 0;
    }

    public static Money min(Money a, Money b) {
        requireSameCurrency(a, b);
        return a.amount.compareTo(b.amount) <= 0 ? a : b;
    }

    private static void requireSameCurrency(Money a, Money b) {
        if (!a.currency.equals(b.currency)) {
            throw new IllegalArgumentException("different currencies: " + a.currency + ", " + b.currency);
        }
    }
}
