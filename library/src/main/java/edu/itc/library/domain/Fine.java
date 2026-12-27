package edu.itc.library.domain;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import java.time.LocalDate;
import java.util.UUID;

@Entity
public class Fine {
    @Id
    private UUID id = UUID.randomUUID();
    @OneToOne(optional = false)
    private Loan loan;
    @Embedded
    private Money amount;
    private LocalDate issuedOn;
    private LocalDate paidOn;   // null while the fine is open

    protected Fine() {}   // JPA only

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
