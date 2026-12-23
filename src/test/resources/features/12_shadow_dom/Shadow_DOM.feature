@lab @shadow-dom
Feature: Shadow DOM
  Web components hide their markup in a shadow root. Selenium 4 reaches open shadow roots
  with getShadowRoot(); only CSS selectors work inside them.

  Background:
    Given the practice page "shadow.html" is open

  Scenario: Read and click inside a shadow root
    Then the badge inside the shadow root shows "Arun Kumar"
    And following the user inside the shadow root shows "Following"
