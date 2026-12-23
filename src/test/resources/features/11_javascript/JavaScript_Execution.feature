@lab @javascript
Feature: JavaScript execution
  JavascriptExecutor for scrolling and reading values. Use it sparingly: a JavaScript click
  skips the checks a real user's click goes through.

  Background:
    Given the practice page "javascript.html" is open

  Scenario: Scroll an element into view, then click it like a user
    When the user scrolls the offer into view and claims it
    Then the offer status is "Offer claimed"

  Scenario: Read values with JavaScript
    Then JavaScript reads the read-only code as "SAVE-2026"
    And JavaScript reads the page title as "JavaScript execution"
