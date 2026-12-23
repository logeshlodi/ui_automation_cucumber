@lab @data-driven @forms
Feature: Data-driven registration
  Two ways to feed data into one flow: a data table for one record, and a Scenario Outline
  for many records including invalid ones.

  Background:
    Given the practice page "form.html" is open

  Scenario: Register with a data table
    When the user registers with:
      | name       | Linda Anderson |
      | track      | Playwright     |
      | session    | Afternoon      |
      | newsletter | yes            |
    Then the registration summary is "Linda Anderson registered for Playwright (Afternoon) with newsletter"

  Scenario Outline: Register <name> for <track>
    When the user registers as "<name>" for "<track>" in the "<session>" session
    Then the registration summary is "<summary>"

    Examples: Valid registrations
      | name        | track       | session   | summary                                                          |
      | Priya Raman | Selenium    | Morning   | Priya Raman registered for Selenium (Morning) without newsletter |
      | Arun Kumar  | API testing | Afternoon | Arun Kumar registered for API testing (Afternoon) without newsletter |

    Examples: Missing details
      | name       | track    | session | summary                             |
      | John Smith |          | Morning | Please complete all required fields |
      |            | Selenium | Morning | Please complete all required fields |
