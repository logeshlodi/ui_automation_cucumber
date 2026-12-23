@lab @waits
Feature: Pending timesheets
  The original "Verify pending timesheet" lesson. The practice page answers after a short
  delay, like a real server call, so the steps depend on explicit waits rather than sleeps.

  Background:
    Given the practice Timesheet page is open

  Scenario: An employee with no timesheets
    When the user enters the name as "John Smith"
    And clicks on the View button
    Then the user should see the message as "No Timesheets Found"

  Scenario: An employee with a timesheet waiting for approval
    When the user enters the name as "Linda Anderson"
    And clicks on the View button
    Then the pending timesheet period is "2026-12-14 - 2026-12-20"
