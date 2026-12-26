package edu.itc.library.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Entity
public class Loan {
    @Id
    private UUID id = UUID.randomUUID();
    @ManyToOne(optional = false)
    private Member member;
    @ManyToOne(optional = false)
    private Copy copy;
    @ManyToOne
    private Librarian issuedBy;   // null for self-service borrowing
    private LocalDate borrowedOn;
    private LocalDate dueOn;
    private LocalDate returnedOn;   // null while the copy is out

    protected Loan() {}   // JPA only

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

    public UUID id() { return id; }
    public Member member() { return member; }

    public Copy copy() { return copy; }

    public Librarian issuedBy() { return issuedBy; }

    public LocalDate borrowedOn() { return borrowedOn; }

    public LocalDate dueOn() { return dueOn; }

    public LocalDate returnedOn() { return returnedOn; }
}
