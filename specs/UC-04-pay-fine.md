USE CASE UC-04  Pay fine
Scope         : Campus Library System (system use case)
Level         : User goal
Primary actor : Member
Supporting actor : CampusPay (payment provider)
Goal          : A Member settles outstanding fines so borrowing is allowed again.
Stakeholders  : Member - wants to pay once, correctly, and get a receipt;
                Library - wants the fine recorded as paid only when money is received;
                CampusPay - wants clear, unique payment requests;
                Director (offstage) - wants accurate financial records
Preconditions : Member holds a valid university card; the Member has at least one unpaid fine
Minimal guar. : If any step fails, no fine is marked paid and no charge is recorded as complete
Success guar. : The selected fines are marked PAID; the payment is recorded;
                the Member has a receipt; if the remaining total is 10.00 or less,
                borrowing is no longer blocked (R4)
Trigger       : Member asks to pay outstanding fines

Main success scenario
  1. Member asks to pay outstanding fines
  2. System authenticates the Member (UC-11 Authenticate, via University IdP)
  3. System presents the unpaid fines and their total (R4: 0.50 per day)
  4. Member selects the fines to pay
  5. System requests the payment of the selected total from CampusPay
  6. CampusPay confirms the payment
  7. System marks the selected fines PAID and records the payment
  8. System issues a receipt to the Member

Extensions
  2a. IdP rejects the card:
      2a1. System refuses the request with reason AUTH_FAILED.
      Use case fails.
  3a. The Member has no unpaid fines:
      3a1. System informs the Member that nothing is owed.
      Use case ends successfully with no payment.
  5a. CampusPay declines the payment:
      5a1. System keeps all fines unpaid and informs the Member of the decline reason.
      5a2. Member chooses a different payment method; use case resumes at step 5.
      Otherwise the use case fails.
  5b. CampusPay is unreachable (no answer within the timeout):
      5b1. System keeps all fines unpaid and records no payment.
      5b2. System informs the Member that payment is not possible now.
      Use case fails.

Special requirements: Payment confirmation is not recorded twice for one request
Business rules    : R4 (0.50/day, block above 10.00)
Open issues       : If CampusPay times out after charging, how is the payment reconciled?