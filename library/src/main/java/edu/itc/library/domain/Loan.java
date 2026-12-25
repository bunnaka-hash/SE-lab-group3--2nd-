package edu.itc.library.domain;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {
    private final Member member;
    private final Copy copy;
    private final Librarian issuedBy;
    private final LocalDate borrowedOn;
    private final LocalDate dueOn;
    private LocalDate returnedOn;   // null while the copy is out

    public Loan(Member member, Copy copy, Librarian issuedBy, LocalDate borrowedOn, LocalDate dueOn) {
        this.member = member;
        this.copy = copy;
        this.issuedBy = issuedBy;
        this.borrowedOn = borrowedOn;
        this.dueOn = dueOn;
    }

    public boolean isOverdue(LocalDate today) {
        return returnedOn == null && today.isAfter(dueOn);
    }

    /** Days past the due date, counted up to the return date once the copy is back. Never negative. */
    public long daysLate(LocalDate today) {
        LocalDate end = returnedOn != null ? returnedOn : today;
        return Math.max(0, ChronoUnit.DAYS.between(dueOn, end));
    }

    /** UC-04: closes the loan. */
    public void giveBack(LocalDate today) {
        if (returnedOn != null) {
            throw new IllegalStateException("loan already closed");
        }
        returnedOn = today;
    }

    public Member member() { return member; }

    public Copy copy() { return copy; }

    public Librarian issuedBy() { return issuedBy; }

    public LocalDate borrowedOn() { return borrowedOn; }

    public LocalDate dueOn() { return dueOn; }

    public LocalDate returnedOn() { return returnedOn; }
}
