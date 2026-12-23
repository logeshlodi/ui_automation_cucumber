@lab @assertions
Feature: Soft assertions
  One check per field, all reported together if several fail, using AssertJ SoftAssertions.

  Scenario: Every field on the profile card is correct
    Given the practice page "profile.html" is open
    Then the profile card shows:
      | name     | Priya Raman               |
      | role     | Software Engineer in Test |
      | email    | priya.raman@example.com   |
      | location | Chennai                   |
