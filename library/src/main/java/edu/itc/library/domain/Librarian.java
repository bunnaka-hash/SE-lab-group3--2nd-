package edu.itc.library.domain;

public class Librarian {
    private final String employeeId;
    private final String name;
    private final Email email;

    public Librarian(String employeeId, String name, Email email) {
        this.employeeId = employeeId;
        this.name = name;
        this.email = email;
    }

    public String employeeId() { return employeeId; }

    public String name() { return name; }

    public Email email() { return email; }
}
