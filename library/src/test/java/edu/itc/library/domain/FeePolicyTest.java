package edu.itc.library.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

class FeePolicyTest {
    private static final LocalDate DUE = LocalDate.of(2026, 9, 25);

    private final FeePolicy daily = new DailyFeePolicy();
    private final FeePolicy flat = new FlatFeePolicy();

    @Test
    void dailyPolicyChargesFiftyCentsPerDay() {
        assertEquals(Money.of("1.50"), daily.compute(loan(), DUE.plusDays(3)));
    }

    @Test
    void flatPolicyChargesFiveOnce() {
        assertEquals(Money.of("5.00"), flat.compute(loan(), DUE.plusDays(3)));
    }

    @Test
    void dailyPolicyIsCappedAtTwenty() {
        assertEquals(Money.of("20.00"), daily.compute(loan(), DUE.plusDays(100)));
    }

    @Test
    void loanReturnedOnTimeCostsNothing() {
        Loan loan = loan();
        loan.giveBack(DUE);
        LocalDate later = DUE.plusDays(10);   // asking later must not make it late
        assertEquals(Money.ZERO, daily.compute(loan, later));
        assertEquals(Money.ZERO, flat.compute(loan, later));
    }

    private static Loan loan() {
        Member ann = new Student("M-1", "Ann", new Email("ann@itc.edu"), ContactPreference.EMAIL,
                "S-1001", "Software Engineering");
        Librarian librarian = new Librarian("L-1", "Lee", new Email("lee@itc.edu"));
        Copy copy = new Book(new Isbn("978-0134685991"), "Effective Java", List.of("Joshua Bloch"), 2018)
                .addCopy("BC-1", "A1");
        return new Loan(ann, copy, librarian, DUE.minusDays(ann.loanPeriodDays()), DUE);
    }
}
