@ai
Feature: AI-assisted Gherkin drafting
  The optional AI profile turns acceptance criteria into a concise scenario draft.

  Scenario: Draft a login scenario from acceptance criteria
    When I ask the AI assistant to draft a scenario from:
      """
      An administrator signs in with valid credentials and reaches the dashboard.
      """
    Then the draft contains executable Gherkin structure
