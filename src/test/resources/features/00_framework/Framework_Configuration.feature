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

  Scenario Outline: Resolve a drop-down strategy named in a feature file
    When a feature file asks for the drop-down strategy "<name>"
    Then the framework uses the "<strategy>" strategy

    Examples:
      | name  | strategy |
      | text  | TEXT     |
      | Value | VALUE    |
      | INDEX | INDEX    |

  Scenario: Reject a misspelt drop-down strategy instead of silently doing nothing
    When a feature file asks for the drop-down strategy "label"
    Then the framework rejects it with a message listing text, value and index
