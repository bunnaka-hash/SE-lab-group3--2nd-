@task-4
Feature: UC-01 Borrow book

  Background:
    Given member "s1234" holds a valid university card
    And the IdP authenticates card "s1234"
    And "s1234" holds fewer than 5 open loans

  Scenario: Main success scenario
    Given copy "C-778" of "Clean Code" is on the shelf
    And "s1234" has no outstanding fine
    When "s1234" borrows copy "C-778"
    Then a loan for "C-778" exists with due date 28 days from today
    And copy "C-778" is marked ON_LOAN
    And "s1234" is informed of the due date

  Scenario: 2a IdP rejects the card
    Given the IdP rejects card "s1234"
    When "s1234" borrows copy "C-778"
    Then the loan is refused with reason AUTH_FAILED
    And no loan for "C-778" exists
    And copy "C-778" is still AVAILABLE

  Scenario: 3a Outstanding fine above the limit
    Given "s1234" owes a fine of 12.50
    When "s1234" borrows copy "C-778"
    Then the loan is refused with reason FINE_LIMIT
    And copy "C-778" is still AVAILABLE
    And "s1234" is offered to pay the fine

  Scenario: 4a Copy reserved for another member
    Given copy "C-778" is reserved for "s9999"
    When "s1234" borrows copy "C-778"
    Then the loan is refused with reason RESERVED
    And no loan for "C-778" exists

  Scenario: 4b Copy not available
    Given copy "C-778" is ON_LOAN to "s5555"
    When "s1234" borrows copy "C-778"
    Then the loan is refused with reason NOT_AVAILABLE

  Scenario: 5a Loan limit reached
    Given "s1234" holds 5 open loans
    When "s1234" borrows copy "C-778"
    Then the loan is refused with reason LOAN_LIMIT
    And copy "C-778" is still AVAILABLE