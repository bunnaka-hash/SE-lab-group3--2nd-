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
