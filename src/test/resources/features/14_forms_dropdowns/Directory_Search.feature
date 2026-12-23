@lab @forms
Feature: Directory search with a native drop-down
  The original "Verify CEO name" lesson, now run against the bundled practice site.
  It also shows the three ways Selenium's Select class can pick an option.

  Background:
    Given the practice Directory page is open

  Scenario Outline: Find the CEO by selecting the job title by <strategy>
    When the user selects the job title as "<option>" from the drop down using "<strategy>"
    And click the Search button
    Then the user should see the CEO name as "John Smith"

    Examples:
      | strategy | option                  |
      | text     | Chief Executive Officer |
      | value    | ceo                     |
      | index    | 1                       |

  Scenario: A job title with nobody in it shows an empty state
    When the user selects the job title as "Chief Financial Officer" from the drop down using "text"
    And click the Search button
    Then the directory shows the message "No Records Found"
