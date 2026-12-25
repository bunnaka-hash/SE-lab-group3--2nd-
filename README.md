# Lab-08: Class Diagrams

## Task 1 — Domain Model

### 1. Noun Identification

| Noun | Decision | Reason |
|---|---|---|
| Book | Class | Represents a book in the catalogue. |
| Copy | Class | Represents a physical copy of a book. |
| ISBN | Value object | Uniquely identifies a book. |
| Barcode | Attribute of Copy | Identifies a physical copy. |
| Member | Class | Represents a library member. |
| Student | Class (Task 3) | A specialized type of member. |
| Staff | Class (Task 3) | A specialized type of member. |
| Librarian | Class | Represents a person who manages library operations. |
| Loan | Class | Records borrowing and returning a copy. |
| Due date | Attribute of Loan | Stores the expected return date. |
| Reservation | Class | Represents a member's request for a book. |
| Fine | Class | Represents a penalty for an overdue loan. |
| Money | Value object | Represents a monetary amount and currency. |
| Email | Value object | Represents an email address. |
| Fee policy | Class (Task 3) | Defines how overdue fines are calculated. |
| Catalogue | Discard | Represents the collection of books. |
| Notice | Discard | Represents a message sent to a member. |
| Payment gateway | Discard | Represents an external payment service. |
| Card | Discard | Payment processing is handled externally. |
| Shelf | Attribute of Copy | Stores the physical location of a copy. |
| CopyStatus | Enumeration | Represents the possible states of a copy. |
| ReservationStatus | Enumeration | Represents the possible states of a reservation. |

### 2. Discarded Nouns

The catalogue is a collection of books, so it does not need a separate class in this domain model.

A notice is a message sent to a member rather than a persistent domain object.

The payment gateway and payment card belong to an external payment system, so they are outside the scope of this domain model.

### 3. Optional Attributes

- `Loan.returnedOn` is optional (0..1) and is null while the copy is still borrowed.
- `Fine.paid` indicates whether the fine has been paid.

## Task 2: Associations, multiplicity and navigability

![Task 2 diagram](diagrams/task2-associations.png)

### Justification table

| Pair          | Part exists alone? | Shared? | Who creates? | Delete cascades? | Decision |
|---------------|--------------------|---------|--------------|------------------|----------|
| Book / Copy   | No, a copy is always a copy of one book | No, it belongs to one book only | Book, when a librarian adds a copy (UC-08) | Yes, deleting a book deletes its copies | Composition `*--` |
| Member / Loan | No, a loan needs a member | Yes, it also refers to a copy and a librarian | The borrowing process (UC-03) | No, loan history must be kept | Plain association |

### Why these decisions

(write 2-3 sentences here)

### Navigability

| Association | Direction | Reason |
|-------------|-----------|--------|
| Member / Loan | both ways | UC-03 counts a member's active loans; UC-04 finds the member from the loan |
| Loan / Copy | Loan to Copy | UC-04 must find the copy being returned |
| Loan / Librarian | Loan to Librarian | The loan records who issued it (UC-03) |
| Reservation / Book | Reservation to Book | A reservation is for a book, not a specific copy (UC-05) |
| Reservation / Member | Reservation to Member | UC-04 notifies the member who reserved the book |
| Fine / Loan | Fine to Loan | A fine is issued for one overdue loan (UC-04) |
| Member / Fine | Member to Fine | UC-03 checks for unpaid fines |

## Task 3: Generalization, interfaces and abstract classes

![Task 3 diagram](diagrams/task3-hierarchy.png)

### Why Member is an abstract class and NotificationChannel is an interface

`Member` is an abstract class because students and staff share state and behaviour: both have a name, an email, loans and fines, and `canBorrow()` is written once for both. Only the loan limit and the loan period differ, so only `maxLoans()` and `loanPeriodDays()` are abstract. An interface cannot hold those fields, so each subclass would have to repeat them. `NotificationChannel` is an interface because e-mail and SMS share no state and no code, only the promise that they can `send(...)` a notification and say which preference they support. An abstract class there would have nothing to put in it, and it would use up the single superclass each channel is allowed.

### Notes

- Simple read accessors such as `name()` are left out of the diagram, because the lab does not allow getters as operations.
- `EmailChannel`, `SmsChannel`, `StripePaymentGateway`, `FineService` and `NotificationService` are design only in Task 3. Their code belongs to Tasks 4 and 5. `Reservation` also has no code yet.
- `FlatFeePolicy.cap()` returns the fee itself, which means the flat fee is never reduced.

## Task 4: translation table

| Diagram element | Java construct | JPA annotation |
|---|---|---|
| Class Book | class `Book`, `Isbn` identifier | `@Entity`, `@EmbeddedId` |
| «abstract» Member | `abstract class Member` | `@Entity`, `@Inheritance(JOINED)` |
| Student, Staff generalization | `extends Member` | `@Entity` |
| «record» Money, Email | `record` | `@Embeddable`, `@Embedded` |
| «enumeration» CopyStatus | `enum` | `@Enumerated(STRING)` |
| Book 1 ◆ 1..* Copy | private `List<Copy>`, created by `addCopy` | `@OneToMany(cascade = ALL, orphanRemoval = true)`, `@JoinColumn` |
| Loan → 1 Copy, Member | field | `@ManyToOne(optional = false)` |
| Member → 0..* Loan | `List<Loan>` | `@OneToMany(mappedBy = "member")` |
| Fine 0..1 → 1 Loan | field | `@OneToOne(optional = false)` |
| BorrowResult | sealed interface with two records | not persisted |
| «interface» LoanRepository | interface in `domain` | implemented by a Spring Data interface |

### Deviations
- Entities are not final and have a protected no-argument constructor for JPA.
- Entity fields are not final, because JPA populates them after construction.
- `Member.loans` holds all loans; `activeLoans()` filters out returned ones.
- `Member` and `Loan` are linked in both directions.
- `issuedBy` is 0..1 (not 1), because `borrow(copy, today)` receives no librarian.
- `authors` and `publishedYear` are in the analysis diagram but not yet in the Java class.
- "At least one copy" and "at most three reservations" are not enforced in code.
- `web`, `service` and `infrastructure` classes are design only at this stage.