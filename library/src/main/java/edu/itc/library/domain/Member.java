package edu.itc.library.domain;

import java.util.ArrayList;
import java.util.List;

public abstract class Member {
    private final String memberId;
    private final String name;
    private final Email email;
    private final ContactPreference contactPreference;
    private final List<Loan> loans = new ArrayList<>();
    private final List<Fine> fines = new ArrayList<>();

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
