package edu.itc.library.domain;

import java.time.LocalDate;

public class Fine {
    private final Loan loan;
    private final Money amount;
    private final LocalDate issuedOn;
    private LocalDate paidOn;   // null while the fine is open

    public Fine(Loan loan, Money amount, LocalDate issuedOn) {
        this.loan = loan;
        this.amount = amount;
        this.issuedOn = issuedOn;
    }

    public void markPaid() {
        paidOn = LocalDate.now();
    }

    public Loan loan() { return loan; }

    public Money amount() { return amount; }

    public LocalDate issuedOn() { return issuedOn; }

    public LocalDate paidOn() { return paidOn; }
}
