# Campus Library System use cases

| ID | Name | Primary actor | Goal | Requirements covered |
|---|---|---|---|---|
| UC-01 | Borrow book | Member | A Member borrows an available book. | R1, R4, R10 |
| UC-02 | Return book | Member | A Member returns a borrowed book. | R2 |
| UC-03 | Reserve book | Member | A Member reserves a book that is unavailable. | R3 |
| UC-04 | Pay fine | Member | A Member pays an outstanding fine. | R4, R5 |
| UC-05 | Search catalogue | Member | A Member or Visitor searches the library catalogue. | R9 |
| UC-06 | View my account | Member | A Member views their account and loan information. | R9 |
| UC-07 | Manage catalogue | Librarian | A Librarian maintains catalogue entries. | R6 |
| UC-08 | Extend loan | Librarian | A Librarian extends a Member's loan. | R7 |
| UC-09 | Waive fine | Librarian | A Librarian waives a Member's fine. | R7 |
| UC-10 | Send due-date reminders | Time | Time triggers the system to send due-date reminders. | R8 |

The Visitor also participates in UC-05. University IdP supports UC-01 and UC-06, CampusPay supports UC-04, and the Mail relay supports UC-03 and UC-10. The full association-only diagram is [diagrams/library-v1.puml](diagrams/library-v1.puml), rendered as [diagrams/library-v1.png](diagrams/library-v1.png).

## Task 3: library-v2 (include, extend, generalization)

Diagram: [diagrams/library-v2.puml](diagrams/library-v2.puml), rendered as [diagrams/library-v2.png](diagrams/library-v2.png).

New use cases in v2:

| ID | Name | Primary actor | Goal | Requirements covered |
|---|---|---|---|---|
| UC-11 | Authenticate | (included only) | The system confirms a Member's identity with the University IdP. | R10 |
| UC-12 | Request purchase | Staff | A Staff member suggests a title for the library to buy. | Director interview: "staff may suggest titles to buy" |

### Justification table

| Relationship | From → To | Reason | Alternative considered |
|---|---|---|---|
| include | UC-01, UC-02, UC-03, UC-04, UC-06 → UC-11 Authenticate | R10: each of these needs the member's identity every time, with the same steps (card check by the IdP). Writing them once avoids repeating them in five specs. | Copy the authentication steps into every spec (duplication). |
| include | UC-12 → UC-11 Authenticate | The system must know the requester is Staff before it accepts a purchase request, so the same identity steps run every time. | Leave UC-12 unauthenticated (anyone could pose as staff). |
| association (moved) | UC-11 Authenticate — University IdP | Only Authenticate talks to the IdP, so the IdP association moved off UC-01 and UC-06. | Keep IdP lines on every use case (redundant with the include). |
| not included | UC-05 Search catalogue ↛ UC-11 | R9: anonymous Visitors may search, so search needs no identity. | Include Authenticate (would lock out Visitors). |
| extend | UC-04 Pay fine → UC-02 Return book, extension point *fine outstanding* | R4: only a late return with a fine may offer payment right away, so it is optional. Return book works without knowing about fines. Member keeps a direct association to Pay fine for paying later. | Include (wrong: not every return has a fine). |
| generalization | Student → Member, Staff → Member | Students and Staff share every Member goal (borrow, return, reserve, pay, search, view account), so the shared associations stay on Member. Staff adds UC-12 Request purchase, which only Staff has. | Two unrelated actors, which would double the association lines (6 + 7 = 13 instead of 6 + 1). |
| **rejected** generalization | Pay online (CampusPay) / Pay cash at desk → UC-04 Pay fine | R5: both share the goal, but the steps differ only at the payment step (online redirect vs. Librarian records cash). One use case with two alternative flows (4a CampusPay, 4b cash at desk) covers it. | Kept as alternative flows 4a/4b in the UC-04 spec. |
| **rejected** generalization | Member → Visitor | A Member can also search, but Visitor means "not signed in". Making Member a kind of Visitor saves one line and confuses the roles. | Keep a separate Member — UC-05 association. |

Counts in library-v2: associations 16 · include 6 · extend 1 · generalization 2. Associations (16) still outnumber includes plus extends (7).

---

# Task 4: Use Case Specifications and Gherkin

## Deliverables

| File | Description |
|---|---|
| specs/UC-01-borrow-book.md | Fully dressed specification for Borrow book |
| specs/UC-01-borrow-book.feature | Gherkin scenarios for Borrow book |
| specs/UC-02-return-book.md | Fully dressed specification for Return book |
| specs/UC-04-pay-fine.md | Fully dressed specification for Pay fine |

## Specification contents

Each use case specification includes:
- Scope and use case level.
- Primary actor and stakeholder interests.
- Preconditions and trigger.
- Minimal guarantee and success guarantee.
- Main success scenario.
- Alternative and exception flows.
- Special requirements and business rules.

## Gherkin scenarios

UC-01 Borrow book includes:
- Main success scenario.
- 2a: University IdP rejects the card.
- 3a: Outstanding fine above 10.00.
- 4a: Copy reserved by another member.

The Gherkin Background defines the common member authentication preconditions.

## Business rules

- R3: Reservations are held for 3 days.
- R4: Late returns incur a fine of 0.50 per day.
- R4: Members with outstanding fines above 10.00 cannot borrow.

## Validation

Gherkin scenarios are linked to the BorrowBookTest planned test methods in traceability.md.

---

# Task 5: Traceability and Review

## Deliverables

| File | Description |
|---|---|
| traceability.md | Requirements-to-use-cases matrix and planned test coverage |
| review.md | Review of the flawed UML diagram |
| diagrams/library-final.puml | Final PlantUML source |
| diagrams/library-final.png | Final rendered UML diagram |

## Final six-point UML checklist

- [x] 1. System boundary is clearly named Campus Library System.
- [x] 2. Primary actors are on the left and supporting actors on the right.
- [x] 3. Use cases represent user goals and have stable IDs.
- [x] 4. Include and extend relationships have correct directions and conditions.
- [x] 5. Actor generalization points toward the parent actor.
- [x] 6. Requirements, use cases and planned tests are traceable.

## Final model notes

- 12 use cases: UC-01 to UC-12.
- UC-11 Authenticate is the shared authentication subfunction.
- UC-12 Request purchase is an additional feature pending product owner confirmation (OQ-1).
- R8 notifications are represented through UC-03, UC-04 and UC-10.
- Time is represented as the trigger for due-date reminders.

## Validation

PlantUML validation:

```bash
java -jar tools/plantuml.jar -checkonly diagrams/library-final.puml
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/library-final.puml
```

