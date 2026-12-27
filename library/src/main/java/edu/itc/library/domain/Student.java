package edu.itc.library.domain;

import jakarta.persistence.Entity;

@Entity
public class Student extends Member {
    private String studentNo;
    private String programme;

    protected Student() {}   // JPA only

    public Student(String memberId, String name, Email email, ContactPreference contactPreference,
                   String studentNo, String programme) {
        super(memberId, name, email, contactPreference);
        this.studentNo = studentNo;
        this.programme = programme;
    }

    @Override
    public int maxLoans() { return 5; }

    @Override
    public int loanPeriodDays() { return 14; }

    public String studentNo() { return studentNo; }

    public String programme() { return programme; }
}
