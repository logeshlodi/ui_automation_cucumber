@lab @frames
Feature: Working inside iframes
  WebDriver only sees one document at a time, so it must switch into a frame and back out.

  Background:
    Given the practice page "frames.html" is open

  Scenario Outline: Switch into a frame by <how>
    When the user switches into the editor frame by "<how>" and saves the note "Call the vendor"
    Then the frame shows "Saved: Call the vendor"

    Examples:
      | how     |
      | id      |
      | name    |
      | element |

  Scenario: Go into a nested frame and come all the way back out
    When the user switches into the editor frame by "id" and saves the note "Draft"
    Then the nested frame says "Hello from the nested frame"
    And after leaving the frames the main page says "This text lives in the main page."
