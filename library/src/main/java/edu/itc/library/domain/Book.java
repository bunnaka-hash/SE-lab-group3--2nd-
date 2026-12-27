package edu.itc.library.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Book {
    @EmbeddedId
    private Isbn isbn;
    private String title;
    @ElementCollection
    private List<String> authors = new ArrayList<>();
    private int publishedYear;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "book_isbn", nullable = false)
    private List<Copy> copies = new ArrayList<>();

    protected Book() {}   // JPA only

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

    public List<String> authors() { return List.copyOf(authors); }

    public int publishedYear() { return publishedYear; }
}
