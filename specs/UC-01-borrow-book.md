USE CASE UC-01  Borrow book
Scope         : Campus Library System (system use case)
Level         : User goal
Primary actor : Member
Goal          : A Member takes a library copy on loan for a fixed period.
Stakeholders  : Member - wants to borrow quickly and know the due date;
                Library - wants every loan recorded and no copy lent twice or against a reservation;
                Director (offstage) - wants fines enforced and the collection protected from loss
Preconditions : Member holds a valid university card; the copy exists in the catalogue;
                Member has fewer than 5 open loans; University IdP is reachable
Minimal guar. : If any step fails, no loan record exists, the copy status is unchanged,
                the Member's fines are unchanged, and the refusal reason is reported
Success guar. : A loan record exists for the Member and the copy, due date is 28 days from today,
                the copy is ON_LOAN, any reservation by this Member for the copy is fulfilled,
                and the Member has been informed of the due date
Trigger       : Member presents a copy and the university card at a terminal or kiosk

Main success scenario
  1. Member presents the university card and the copy
  2. System authenticates the Member (UC-11 Authenticate, via University IdP)
  3. System verifies that the Member's outstanding fines do not exceed 10.00 (R4)
  4. System verifies that the copy is available and not reserved for another member (R3)
  5. System verifies that the Member holds fewer than 5 open loans
  6. System creates the loan with a due date 28 days from today
  7. System marks the copy ON_LOAN
  8. System confirms the loan and presents the due date
  9. Member takes the copy

Extensions
  2a. IdP rejects the card:
      2a1. System refuses the request with reason AUTH_FAILED.
      Use case fails.
  3a. Outstanding fines exceed 10.00 (R4):
      3a1. System refuses the loan with reason FINE_LIMIT and offers payment (UC-04 Pay fine).
      3a2. If the Member pays until the total is 10.00 or less, the use case resumes at step 3.
      Otherwise the use case fails.
  4a. The copy is reserved for another member (R3):
      4a1. System refuses the loan with reason RESERVED.
      Use case fails.
  4b. The copy is already on loan or not available:
      4b1. System refuses the loan with reason NOT_AVAILABLE.
      Use case fails.
  5a. The Member already holds 5 open loans:
      5a1. System refuses the loan with reason LOAN_LIMIT.
      Use case fails.

Special requirements: System responds within 3 seconds after authentication;
                      the due date is presented in a form readable by screen readers
Business rules    : R3 (hold 3 days), R4 (0.50/day, block above 10.00)
Open issues       : Is the 5-loan limit a business rule with its own R number?
                    Does a reservation by the same Member count as "reserved for another member"? (assumed no)