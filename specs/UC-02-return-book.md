USE CASE UC-02  Return book
Scope         : Campus Library System (system use case)
Level         : User goal
Primary actor : Member
Goal          : A Member gives back a borrowed copy and closes the loan.
Stakeholders  : Member - wants proof that the copy is returned and no wrong fine;
                Library - wants the copy back in circulation and its condition known;
                Director (offstage) - wants fines collected and damage tracked
Preconditions : The copy has an open loan; the copy is physically presented to the library
Minimal guar. : If any step fails, the loan stays open and the copy status is unchanged
Success guar. : The loan is closed with the return date; the copy is AVAILABLE
                (or HELD or DAMAGED, see extensions); a fine exists if the return was late;
                the Member has a confirmation of the return
Trigger       : Member hands over a copy at a terminal or kiosk

Main success scenario
  1. Member hands over the copy
  2. System identifies the open loan of the copy
  3. Member states the condition of the copy as undamaged
  4. System compares the return date with the due date and finds the return on time
  5. System closes the loan with the return date
  6. System marks the copy AVAILABLE
  7. System confirms the return to the Member

Extensions
  2a. No open loan exists for the copy:
      2a1. System refuses the return with reason NO_OPEN_LOAN.
      Use case fails.
  3a. Member reports the copy as damaged:
      3a1. System records the damage report.
      3a2. System marks the copy DAMAGED instead of AVAILABLE in step 6 and flags it for staff review.
      Use case continues at step 4.
  4a. The return is late (R4):
      4a1. System creates a fine of 0.50 per day late.
      4a2. System offers to pay the fine now (UC-04 Pay fine).
      Use case continues at step 5, whether or not the Member pays.
  6a. Another member has reserved the copy (R3):
      6a1. System marks the copy HELD for the reserving member for 3 days and notifies that member.
      Use case continues at step 7.

Special requirements: The return is confirmed within 3 seconds
Business rules    : R3 (hold 3 days), R4 (0.50/day, block above 10.00)
Open issues       : Who decides the damage charge, if any?