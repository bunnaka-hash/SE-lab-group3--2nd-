package edu.itc.library.domain;

import java.util.ArrayList;
import java.util.List;

public class Book {
    private final Isbn isbn;
    private final String title;
    private final List<String> authors;
    private final int publishedYear;
    private final List<Copy> copies = new ArrayList<>();

    public Book(Isbn isbn, String title, List<String> authors, int publishedYear) {
        this.isbn = isbn;
        this.title = title;
        this.authors = List.copyOf(authors);
        this.publishedYear = publishedYear;
    }

    /** Composition: only the book creates its copies. */
    public Copy addCopy(String barcode, String shelf) {
        Copy copy = new Copy(barcode, shelf);
        copies.add(copy);
        return copy;
    }

    public List<Copy> copies() { return List.copyOf(copies); }

    public Isbn isbn() { return isbn; }

    public String title() { return title; }

    public List<String> authors() { return authors; }

    public int publishedYear() { return publishedYear; }
}
