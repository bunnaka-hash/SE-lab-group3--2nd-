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
| «enumeration» CopyStatus, ContactPreference | `enum` | `@Enumerated(STRING)` |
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
- `Member.memberId` is a `String` key, matching the Task 3 diagram, not a `UUID`.
- `Isbn` implements `Serializable` because it is an embedded key.
- `issuedBy` is 0..1 (not 1), because `borrow(copy, today)` receives no librarian.
- `authors` is stored in its own table with `@ElementCollection`.
- `borrow` checks the loan limit and copy status only; unpaid fines are checked by `canBorrow()`.
- "At least one copy" and "at most three reservations" are not enforced in code.
- At the Task 4 stage, `web`, `service` and `infrastructure` classes are design only; some are implemented in Task 5 and the Challenge.
## Task 5: SOLID review of `LibraryManager`

The god class is kept as given in [`legacy/LibraryManager.java`](legacy/LibraryManager.java), marked `@Deprecated`. It sits outside `library/src` on purpose: it has no imports and uses libraries the project does not have, so it would break the build.

### Before

![Task 5 before](diagrams/task5-before.png)

### Smells

| # | Smell | SOLID | Explanation |
|---|-------|-------|-------------|
| 1 | SQL, mail, SMS, payment, CSV and PDF in one class | S | It has many unrelated reasons to change. |
| 2 | `"STUDENT"` / `"STAFF"` string switch for limit and period | O | A new member type means editing `borrow()`. |
| 3 | `if pref == 'SMS' ... else mail` branch | O | A new channel means editing `sendOverdueNotices()`. |
| 4 | Fine rule (0.50 per day, cap 20, staff free) hard-coded in `computeFine` | O, S | Changing the fee rule means editing the class that also does loans and reports. |
| 5 | Direct dependency on `StripeClient` | D | Business logic depends on one payment vendor and cannot be tested without it. |
| 6 | Direct dependency on `JdbcTemplate`, with SQL inside business methods | D | Loan rules are tied to the database schema. |
| 7 | Every caller sees all operations of the class | I | A caller that only borrows also depends on reports, export and payment. |
| 8 | Member data is an untyped `Map`, and an unknown type silently gets limit 0 but 30 days | L, O | There is no `Member` type that callers can rely on or substitute. |

### After

![Task 5 after](diagrams/task5-after.png)

Every arrow leaving `service` ends in `domain`, except calls from one service to another, which stay inside `service`. No service has more than four associations.

Design decisions beyond the five services in the task sheet:

- `ReturnService` is split from `LoanService`, which would otherwise have five associations.
- `MemberService` takes `registerMember`, which fits none of the five services.
- `FineRepository`, `CopyRepository`, `BookRepository`, `CatalogueExporter` and `ReportWriter` are added so that no service depends on a technology class.

### Refactoring table

| # | Change | Principle | Before | After |
|---|--------|-----------|--------|-------|
| 1 | Split `LibraryManager` into services by responsibility | SRP | 1 class, 8 operations, 5 technologies | `LoanService`, `ReturnService`, `FineService`, `NotificationService`, `CatalogueService`, `ReportService`, `MemberService` |
| 2 | Member type string switch → polymorphic `maxLoans()` | OCP, LSP | `"STUDENT".equals(type) ? 5 : ...` | `Member.maxLoans()` and `loanPeriodDays()` overridden |
| 3 | Fine calculation moved behind a fee policy (implemented) | OCP, SRP | `computeFine(loanId, today)` with fixed numbers | `FineService.assess(loan, today)` → injected `FeePolicy` |
| 4 | Payment behind an interface | DIP | `StripeClient stripe` | `PaymentGateway`, realized by `StripePaymentGateway` |
| 5 | Notification branch → channel list | OCP, DIP | `if pref == 'SMS' ... else ...` | `NotificationChannel`, realized by `EmailChannel`, `SmsChannel` |
| 6 | SQL behind repositories | DIP, SRP | `JdbcTemplate jdbc` in every method | `LoanRepository`, `MemberRepository` etc., realized by JPA classes |
| 7 | PDF and CSV output behind interfaces | DIP, SRP | `PdfWriter pdf`, file I/O | `ReportWriter`, `CatalogueExporter` |
| 8 | Narrow services instead of one wide class | ISP | Callers depend on 8 operations | Callers depend only on the service they use |

### Implemented row and behaviour change

Row 3 is real code: `FineService`, `config/LibraryConfig` (`DailyFeePolicy` as the default bean) and `FineServiceTest`. Row 2 already exists in the Task 3 code (`Member`, `Student`, `Staff`); the other rows are design only.

The old `computeFine` charged staff nothing. `DailyFeePolicy` from Task 3 has no staff exemption, so `FineService.assess` now charges staff the same as students.

## Challenge: reverse-engineer, reconcile, decide

The as-is inventory is represented in [challenge-asis.mmd](./diagrams/challenge-asis.mmd); the reconciled design is [challenge-design.mmd](./diagrams/challenge-design.mmd). The as-is diagram retains each explicitly named field and operation and marks class-valued fields as associations. Operations' project-type parameters and results are shown as dependencies. Primitive and platform types (for example `String`, `UUID`, `Clock`) are shown as types, not project classifiers.

To match the explicit 19-classifier acceptance count, the as-is diagram declares the 15 numbered types plus the four repository interfaces. The inventory also names `NotificationChannel`, `BorrowRequest`, `LoanDto`, `Fine`, `FeePolicy`, `Clock`, `JavaMailSender`, `StripeClient`, `CopyStatus` and `BorrowResult`. Those referenced types remain visible in signatures and dependency/association endpoints; `NotificationChannel` is identified in a note on `EmailChannel` rather than declared as a twentieth inventory classifier. This preserves the requested field associations and parameter dependencies while making the 19 declared inventory classifiers explicit.

### Discrepancies and reconciliation

| # | As-is prototype | Task 4/5 design | Reconciled target / trace |
|---|---|---|---|
| D1 | `Member.email` is a `String`. | Task 4 models email as the `Email` value object. | Keep `Member -> Email`; already implemented by `Member.email()`. |
| D2 | `Book.copies` and `Copy.book` form a bidirectional JPA mapping (`mappedBy`). | Task 2/4 models ownership from `Book` to `Copy` only. | Make the association one-way and composition; code's `Book.addCopy`/`Copy` already follows this direction. **ADR-0001**. |
| D3 | `LoanService` has six dependencies, including `Clock`, `FeePolicy`, and `JavaMailSender`. | Task 5 limits service dependencies and points them at domain ports. | Target `LoanService` has only `LoanRepository`, `MemberRepository`, and `CopyRepository` associations; mail/time concerns do not leak into its design. |
| D4 | `FineService` depends directly on `StripeClient`. | Task 5 places a `PaymentGateway` port in domain. | Wire `FineService` to `PaymentGateway` and `FineRepository`; the concrete Stripe adapter stays in infrastructure. |
| D5 | `RegisterMemberRequest.kind` is an unconstrained string discriminator. | Task 3 uses polymorphic `Member` subclasses rather than a type switch. | Register members through `MemberForm` and `MemberService`; the target has no discriminator string dependency. |
| D6 | There is no `Fine` or `Reservation` entity in the prototype inventory. | Task 1/2 identifies both domain concepts. | Keep `Fine` and `Reservation` and their links in the target domain model. `Fine` already exists in `library`; `Reservation` remains design-level. |
| D7 | `EmailChannel` exists, but no service injects `NotificationChannel`. | Task 3/5 routes notifications through the channel port. | `NotificationService` selects a channel by the member's preference; `EmailChannel` and `SmsChannel` implement the port. **ADR-0002**. |

### ADR-0001: Keep the Book-Copy association unidirectional

Status: accepted | Date: 2026-12-26

#### Context

A book owns its physical copies: the use cases add copies through a book, and the Task 2 composition says a copy has no independent lifecycle. The prototype's JPA `mappedBy` relation also lets a copy navigate back to its book, adding a second object-graph direction that callers do not need.

#### Decision

We model and implement Book-to-Copy as a one-way composition; `Book` creates and exposes its copies, and `Copy` does not retain a `Book` reference.

#### Alternatives

- Keep the bidirectional JPA mapping and maintain both sides on every mutation; rejected because it adds consistency work without a required copy-to-book use case.
- Use a plain association rather than composition; rejected because the library's stated lifecycle makes copies owned parts of a book.

#### Consequences

Book workflows can manage copies without synchronizing an inverse reference, and diagrams express the ownership direction directly. A caller holding only a `Copy` cannot navigate to its `Book`; it must use a catalogue/repository query if that use case is introduced. The existing `Book.addCopy` implementation already satisfies this decision.

### ADR-0002: Route notifications through NotificationChannel

Status: accepted | Date: 2026-12-26

#### Context

The prototype services depend on `JavaMailSender` directly, while notification preferences include more than email and the domain already defines `NotificationChannel`. Sending a notice should not make application services depend on a delivery vendor.

#### Decision

We make `NotificationService` choose a `NotificationChannel` using the member's preference and keep concrete delivery mechanisms outside the service.

#### Alternatives

- Inject `JavaMailSender` into each service; rejected because it couples business workflows to email and makes additional channels require service changes.
- Add a `switch` on preference inside each service; rejected because every caller would duplicate channel selection and change when a channel is added.

#### Consequences

Services depend on the domain port and channel implementations can be replaced or extended independently; a missing matching channel raises an explicit `IllegalStateException`. The trade-off is that runtime configuration must provide a channel for each supported preference. `NotificationService` routes through the port and the infrastructure `EmailChannel` uses `JavaMailSender`; SMTP host and port are configurable with `MAIL_HOST` and `MAIL_PORT` (defaults: `localhost:25`). Focused routing and adapter tests cover these behaviors. SMS remains an explicit unsupported preference until an SMS provider is configured.
