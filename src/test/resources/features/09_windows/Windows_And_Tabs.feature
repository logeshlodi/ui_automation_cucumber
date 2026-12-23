@lab @windows
Feature: Windows and tabs
  Every window or tab has a handle; WebDriver works in one handle at a time.

  Background:
    Given the practice page "windows.html" is open

  Scenario: Follow a link into a new tab and come back
    When the user opens help in a new tab
    Then the new tab shows "Help centre"
    And closing it returns to the page titled "Windows"

  Scenario: Open a blank tab with Selenium 4
    Then opening a blank tab gives 2 open windows
