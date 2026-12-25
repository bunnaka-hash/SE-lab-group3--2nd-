package edu.itc.library.domain;

public class Copy {
    private final String barcode;
    private final String shelf;
    private CopyStatus status = CopyStatus.AVAILABLE;

    Copy(String barcode, String shelf) {
        this.barcode = barcode;
        this.shelf = shelf;
    }

    public void markLost() {
        status = CopyStatus.LOST;
    }

    public String barcode() { return barcode; }

    public String shelf() { return shelf; }

    public CopyStatus status() { return status; }
}
