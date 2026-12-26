package edu.itc.library.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;
import java.util.UUID;

@Entity
public class Reservation {
    @Id
    private UUID id = UUID.randomUUID();
    @ManyToOne(optional = false)
    private Member holder;
    @ManyToOne(optional = false)
    private Book book;
    private LocalDate reservedOn;
    @Enumerated(EnumType.STRING)
    private ReservationStatus status = ReservationStatus.WAITING;

    protected Reservation() {}   // JPA only

    public Reservation(Member holder, Book book, LocalDate reservedOn) {
        this.holder = holder;
        this.book = book;
        this.reservedOn = reservedOn;
    }

    public Member holder() { return holder; }
    public Book book() { return book; }
    public LocalDate reservedOn() { return reservedOn; }
    public ReservationStatus status() { return status; }
}
