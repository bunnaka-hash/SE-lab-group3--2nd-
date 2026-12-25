package edu.itc.library.domain;

public class Staff extends Member {
    private final String department;

    public Staff(String memberId, String name, Email email, ContactPreference contactPreference,
                 String department) {
        super(memberId, name, email, contactPreference);
        this.department = department;
    }

    @Override
    public int maxLoans() { return 10; }

    @Override
    public int loanPeriodDays() { return 30; }

    public String department() { return department; }
}
