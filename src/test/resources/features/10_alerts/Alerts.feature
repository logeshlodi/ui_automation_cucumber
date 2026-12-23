@lab @alerts
Feature: JavaScript alerts, confirms and prompts
  Native browser dialogs block the page until WebDriver switches to them and answers.

  Background:
    Given the practice page "alerts.html" is open

  Scenario: Accept an alert
    When the user accepts the alert
    Then the dialog said "Record saved"
    And the alert result is "Alert closed"

  Scenario Outline: Answer a confirmation
    When the user <answer> the delete confirmation
    Then the dialog said "Delete this record?"
    And the alert result is "<result>"

    Examples:
      | answer    | result           |
      | accepts   | Record deleted   |
      | dismisses | Delete cancelled |

  Scenario: Type an answer into a prompt
    When the user answers the rename prompt with "Quarterly report"
    Then the alert result is "Renamed to Quarterly report"
