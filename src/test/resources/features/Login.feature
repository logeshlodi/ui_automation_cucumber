@ui @smoke
Feature: OrangeHRM login
  A user with configured credentials can access the dashboard.

  Background:
    Given the OrangeHRM login page is open

  Scenario: Sign in to OrangeHRM
    When the user signs in with the configured credentials
    Then the OrangeHRM dashboard is displayed
