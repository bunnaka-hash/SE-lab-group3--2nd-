package edu.itc.library.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

class MemberLoanLimitTest {
    private final LocalDate today = LocalDate.of(2026, 9, 25);
    private final Book book = new Book(new Isbn("978-0134685991"), "Effective Java",
            List.of("Joshua Bloch"), 2018);

    @Test
    void studentCannotExceedFiveLoans() {
        Member ann = student("M-1");
        borrowCopies(ann, 5);

        switch (ann.borrow(book.addCopy("BC-extra", "A1"), today)) {
            case Rejected r -> assertEquals("loan limit 5 reached", r.reason());
            case Borrowed b -> fail("sixth loan must be rejected");
        }
    }

    @Test
    void staffMayBorrowASixthCopy() {
        Member sam = new Staff("M-2", "Sam", new Email("sam@itc.edu"), ContactPreference.EMAIL, "IT");
        borrowCopies(sam, 5);

        switch (sam.borrow(book.addCopy("BC-extra", "A1"), today)) {
            case Borrowed b -> assertEquals(6, sam.activeLoans().size());
            case Rejected r -> fail(r.reason());
        }
    }

    @Test
    void studentDueDateIsFourteenDays() {
        Copy copy = book.addCopy("BC-1", "A1");

        switch (student("M-1").borrow(copy, today)) {
            case Borrowed b -> {
                assertEquals(today.plusDays(14), b.loan().dueOn());
                assertEquals(CopyStatus.ON_LOAN, copy.status());
            }
            case Rejected r -> fail(r.reason());
        }
    }

    @Test
    void copyOnLoanIsRejected() {
        Copy copy = book.addCopy("BC-1", "A1");
        student("M-1").borrow(copy, today);

        switch (student("M-3").borrow(copy, today)) {
            case Rejected r -> assertEquals("copy not available", r.reason());
            case Borrowed b -> fail("a copy cannot be lent twice");
        }
    }

    private void borrowCopies(Member member, int count) {
        for (int i = 0; i < count; i++) {
            switch (member.borrow(book.addCopy("BC-" + i, "A1"), today)) {
                case Borrowed b -> { }
                case Rejected r -> fail(r.reason());
            }
        }
    }

    private static Member student(String id) {
        return new Student(id, "Ann", new Email("ann@itc.edu"), ContactPreference.EMAIL,
                "S-1001", "Software Engineering");
    }
}
