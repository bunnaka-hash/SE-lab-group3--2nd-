package edu.itc.library.domain;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Member {
    @Id
    private String memberId;
    private String name;
    @Embedded
    private Email email;
    @Enumerated(EnumType.STRING)
    private ContactPreference contactPreference;
    @OneToMany(mappedBy = "member")
    private List<Loan> loans = new ArrayList<>();
    @OneToMany
    @JoinColumn(name = "member_id")
    private List<Fine> fines = new ArrayList<>();

    protected Member() {}   // JPA only

    protected Member(String memberId, String name, Email email, ContactPreference contactPreference) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.contactPreference = contactPreference;
    }

    public abstract int maxLoans();

    public abstract int loanPeriodDays();

    /** UC-03: below the loan limit and no unpaid fine. */
    public boolean canBorrow() {
        return activeLoans().size() < maxLoans() && openFines().isEmpty();
    }

    /** UC-03: lends the copy to this member, or says why not. */
    public BorrowResult borrow(Copy copy, LocalDate today) {
        if (activeLoans().size() >= maxLoans()) {
            return new Rejected("loan limit " + maxLoans() + " reached");
        }
        if (copy.status() != CopyStatus.AVAILABLE) {
            return new Rejected("copy not available");
        }
        Loan loan = new Loan(this, copy, null, today, today.plusDays(loanPeriodDays()));
        copy.markOnLoan();
        addLoan(loan);
        return new Borrowed(loan);
    }

    void addLoan(Loan loan) {
        loans.add(loan);
    }

    void addFine(Fine fine) {
        fines.add(fine);
    }

    public List<Loan> activeLoans() {
        return loans.stream().filter(loan -> loan.returnedOn() == null).toList();
    }

    public List<Fine> openFines() {
        return fines.stream().filter(fine -> fine.paidOn() == null).toList();
    }

    public String memberId() { return memberId; }

    public String name() { return name; }

    public Email email() { return email; }

    public ContactPreference contactPreference() { return contactPreference; }
}
