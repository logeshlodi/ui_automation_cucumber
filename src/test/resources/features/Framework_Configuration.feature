@framework @smoke
Feature: Framework configuration
  The framework accepts a small, explicit set of cross-browser targets.

  Scenario Outline: Resolve a supported browser name
    Given a supported browser configuration of "<browser>"
    Then the framework resolves the browser as "<browser>"

    Examples:
      | browser |
      | chrome  |
      | edge    |
      | firefox |
