@lab @actions
Feature: Mouse and keyboard actions
  Gestures that a plain click() cannot do, built with Selenium's Actions API.

  Background:
    Given the practice page "actions.html" is open

  Scenario: Hover to reveal a menu item
    Then hovering over the Settings menu reveals Log out

  Scenario Outline: Perform a <gesture>
    When the user performs a "<gesture>"
    Then the page reports "<result>"

    Examples:
      | gesture          | result              |
      | double-click     | Double-clicked      |
      | right-click      | Context menu opened |
      | Shift+A shortcut | Shortcut received   |
      | drag and drop    | Dropped!            |
