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
