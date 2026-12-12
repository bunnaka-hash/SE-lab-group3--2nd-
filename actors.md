# Actors and boundary - Campus Library System

## Candidates
| Noun from R1-R10 | Actor / inside / not an actor | Reason |
|---|---|---|
| Student, Staff | actor | Roles that borrow; grouped as Member for now |
| Member | actor | Role with its own goals |
| Librarian | actor | Manages catalogue, loans and fines |
| Anonymous visitor | actor | Searches the catalogue |
| University IdP | actor | External system that authenticates cards |
| CampusPay | actor | External system that handles payments |
| Mail relay | actor | External system that sends e-mail |
| Book, copy, title | inside | Data the system manages |
| Loan, reservation, fine | inside | Records the system creates |
| Catalogue, notification | inside | Part of the system |
| University card | not an actor | A means of identification |
| Desk terminal, kiosk | not an actor | Channels to the system, not roles |
| Password | not an actor | Never stored by the library (R10) |
| Database | inside | Implementation detail (not named in R1-R10) |

## Actors
| Id | Actor | Kind | Primary / supporting | Goals or service | From |
|---|---|---|---|---|---|
| A1 | Member (Student, Staff) | person | primary | borrow, return, reserve, pay fine, search, view account | R1-R5, R9 |
| A2 | Librarian | person | primary | manage catalogue, extend loan, waive fine | R6, R7 |
| A3 | Visitor | person | primary | search catalogue | R9 |
| A4 | University IdP | system | supporting | authenticates the university card | R1, R10 |
| A5 | CampusPay | system | supporting | collects fine payments | R5 |
| A6 | Mail relay | system | supporting | delivers notification e-mails | R8 |
| A7 | Time | system (clock event) | primary | triggers due-date reminders | R8 |
| A8 | Student | person | primary | specialises Member (all Member goals) | R1-R5, R9 |
| A9 | Staff | person | primary | specialises Member; also suggests titles to buy (UC-12) | Director interview |

## Boundary: "Campus Library System"
Inside: loans, reservations, fines, catalogue, notification logic

Out of scope:
1. Managing IdP accounts: owned by the university identity provider.
2. Refunds inside CampusPay: handled by the payment provider.
3. Purchasing new titles: a procurement process, not circulation.
4. Delivering e-mail: the mail relay's job; we only hand over messages.

## Decisions
- Kiosk: not an actor. It is a channel through which a Member uses the system.
- Time: actor. The reminder starts with no person asking for it.
- Anonymous visitor: actor. It is an outside role with a goal (search, R9).
- Student and Staff (Task 3): children of Member. Shared goals stay on Member; only Staff has Request purchase (UC-12). The request is in scope; the purchase itself stays out of scope (item 3).