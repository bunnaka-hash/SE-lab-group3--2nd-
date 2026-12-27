package edu.itc.library.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;

@Entity
public class Copy {
    @Id
    private String barcode;
    private String shelf;
    @Enumerated(EnumType.STRING)
    private CopyStatus status = CopyStatus.AVAILABLE;

    protected Copy() {}   // JPA only

    Copy(String barcode, String shelf) {
        this.barcode = barcode;
        this.shelf = shelf;
    }

    void markOnLoan() {
        status = CopyStatus.ON_LOAN;
    }

    public void markLost() {
        status = CopyStatus.LOST;
    }

    public String barcode() { return barcode; }

    public String shelf() { return shelf; }

    public CopyStatus status() { return status; }
}
