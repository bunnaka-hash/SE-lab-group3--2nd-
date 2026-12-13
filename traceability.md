# Traceability Matrix — Campus Library System

## 1. Requirements-to-use-cases matrix

| Req | UC-01 | UC-02 | UC-03 | UC-04 | UC-05 | UC-06 | UC-07 | UC-08 | UC-09 | UC-10 | UC-11 | UC-12 | Test class (JUnit 6) |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| R1  | x | | | | | | | | | | x | | BorrowBookTest |
| R2  | | x | | | | | | | | | | | ReturnBookTest |
| R3  | | | x | | | | | | | | | | ReserveBookTest |
| R4  | x (3a) | x (5a) | | x | | | | | x | | | | FineManagementTest |
| R5  | | | | x | | | | | | | | | PayFineTest |
| R6  | | | | | | | x | | | | | | ManageCatalogueTest |
| R7  | | | | | | | | x | x | | | | LibrarianActionTest |
| R8  | | | x | x | | | | | | x | | | NotificationTest |
| R9  | | | | | x | x | | | | | | | MemberAccountTest |
| R10 | x | x | x | x | | x | | | | | x | x | AuthenticationTest |

## 2. Use-case-to-test mapping

| Use case | Planned test class | Planned test coverage |
|---|---|---|
| UC-01 Borrow book | BorrowBookTest | mainSuccessScenario, ext2aCardRejected, ext3aFineAboveLimit, ext4aCopyReserved |
| UC-02 Return book | ReturnBookTest | mainSuccessScenario, extLateReturnCreatesFine, extCopyReportedDamaged |
| UC-03 Reserve book | ReserveBookTest | reserveAvailableBook, reservationReadyNotification, reservationHoldExpires |
| UC-04 Pay fine | PayFineTest | mainSuccessScenario, extCampusPayDeclines, extCampusPayUnreachable |
| UC-05 Search catalogue | SearchCatalogueTest | searchByTitle, searchByAuthor |
| UC-06 View my account | ViewAccountTest | viewLoans, viewReservations, viewFines |
| UC-07 Manage catalogue | ManageCatalogueTest | addTitle, addCopy, updateTitle, withdrawDamagedCopy |
| UC-08 Extend loan | ExtendLoanTest | extendLoanSuccessfully, recordExtension |
| UC-09 Waive fine | WaiveFineTest | waiveFineWithReason, rejectMissingReason |
| UC-10 Send due-date reminders | ReminderTest | sendReminderTwoDaysBeforeDueDate |
| UC-11 Authenticate | AuthenticationTest | authenticateValidCard, rejectInvalidCard |
| UC-12 Request purchase | RequestPurchaseTest | submitPurchaseRequest |

These are planned Chapter 06 style test classes and method names, not claims that the tests have already been implemented.

## 3. Scenario-level traceability

### UC-01 Borrow book — BorrowBookTest

| Scenario | Test method |
|---|---|
| Main success scenario | mainSuccessScenario |
| 2a IdP rejects card | ext2aCardRejected |
| 3a Outstanding fine above 10.00 | ext3aFineAboveLimit |
| 4a Copy reserved by another member | ext4aCopyReserved |

### UC-02 Return book — ReturnBookTest

| Scenario | Test method |
|---|---|
| Main success scenario | mainSuccessScenario |
| Late return creates fine | extLateReturnCreatesFine |
| Copy reported damaged | extCopyReportedDamaged |

### UC-04 Pay fine — PayFineTest

| Scenario | Test method |
|---|---|
| Main success scenario | mainSuccessScenario |
| CampusPay declines payment | extCampusPayDeclines |
| CampusPay unreachable | extCampusPayUnreachable |

## 4. Findings

### Forward traceability (Requirement → Use case)

- R1–R10 each have at least one corresponding use case.
- R8 is covered by UC-03 (reservation-ready notification), UC-04 (fine-issued notification), and UC-10 (due-date reminders).
- No numbered requirement is left uncovered.

### Backward traceability (Use case → Requirement)

- UC-01 through UC-11 trace to at least one requirement.
- UC-12 Request purchase comes from an additional director interview, not R1–R10.
- Finding OQ-1: The product owner must confirm whether staff purchase suggestions are an approved feature of the project scope.
- Until confirmed, UC-12 remains an explicitly identified scope extension.

### Use case → Test

- Every use case has a planned JUnit 6 test class.
- UC-01, UC-02 and UC-04 have individual methods for their main and extension scenarios.
- UC-10 is time-dependent. Its test should use an injected fixed or controllable Clock instead of relying on the real system clock.
- UC-11 should be tested independently and through its including use cases.

## 5. Open questions

| ID | Question | Reason | Resolution |
|---|---|---|---|
| OQ-1 | Should Staff be allowed to request new book purchases? | UC-12 originates from an additional interview, not R1–R10. | Pending product owner confirmation. |
| OQ-2 | What is the exact loan duration? | The 28-day duration in the example is not explicitly stated in R1–R10. | Confirm the business rule before implementation. |
| OQ-3 | What happens to an uncollected reservation after three days? | R3 states the hold period but not the complete expiry workflow. | Confirm queue handling and notification behavior. |

## 6. Conclusion

The matrix establishes forward traceability from requirements to use cases, backward traceability from use cases to requirements, and planned test coverage for all use cases.

The remaining scope and business-rule questions are recorded for product owner confirmation.
