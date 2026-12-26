package edu.itc.library.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import edu.itc.library.domain.Book;
import edu.itc.library.domain.ContactPreference;
import edu.itc.library.domain.Copy;
import edu.itc.library.domain.Email;
import edu.itc.library.domain.FeePolicy;
import edu.itc.library.domain.Fine;
import edu.itc.library.domain.Isbn;
import edu.itc.library.domain.Librarian;
import edu.itc.library.domain.Loan;
import edu.itc.library.domain.Member;
import edu.itc.library.domain.Money;
import edu.itc.library.domain.Student;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class FineServiceTest {
    private static final LocalDate DUE = LocalDate.of(2026, 9, 25);

    /** 7.00 matches no real rule, so it can only come from this fake. */
    private final FeePolicy fake = new FeePolicy() {
        @Override
        protected Money fee(long daysLate) { return Money.of("7.00"); }

        @Override
        protected Money cap() { return Money.of("7.00"); }
    };

    private final FineService service = new FineService(fake);

    @Test
    void assessDelegatesToPolicy() {
        Loan loan = loan();
        LocalDate today = DUE.plusDays(3);

        Fine fine = service.assess(loan, today).orElseThrow();

        assertEquals(fake.compute(loan, today), fine.amount());
        assertEquals(Money.of("7.00"), fine.amount());
        assertEquals(loan, fine.loan());
        assertEquals(today, fine.issuedOn());
        System.out.println("assessDelegatesToPolicy  fake policy returned "
                + fake.compute(loan, today).amount() + ", service returned " + fine.amount().amount());
    }

    @Test
    void onTimeLoanProducesNoFine() {
        Optional<Fine> fine = service.assess(loan(), DUE);

        assertEquals(Optional.empty(), fine);
        System.out.println("onTimeLoanProducesNoFine  " + fine);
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
