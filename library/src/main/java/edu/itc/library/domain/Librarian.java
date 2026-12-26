package edu.itc.library.domain;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Librarian {
    @Id
    private String employeeId;
    private String name;
    @Embedded
    private Email email;

    protected Librarian() {}   // JPA only

    public Librarian(String employeeId, String name, Email email) {
        this.employeeId = employeeId;
        this.name = name;
        this.email = email;
    }

    public String employeeId() { return employeeId; }

    public String name() { return name; }

    public Email email() { return email; }
}
