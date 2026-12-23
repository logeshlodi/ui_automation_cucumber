@lab @locators
Feature: Locator strategies
  The same Email field found eight ways. In real projects prefer a test attribute, an id or
  a name; reach for XPath only when you must navigate by text or structure.

  Background:
    Given the practice page "locators.html" is open

  Scenario Outline: Locate the Email field by <type>
    When the user locates an element by "<type>" using "<value>"
    Then the located element has the "id" attribute "email"

    Examples:
      | type       | value                                             |
      | id         | email                                             |
      | name       | email                                             |
      | css        | input[data-testid='email-input']                  |
      | xpath      | //label[normalize-space()='Email']/following-sibling::input[1] |
      | class name | form-field                                        |
      | tag name   | input                                             |

  Scenario Outline: Locate a link by its <type>
    When the user locates an element by "<type>" using "<value>"
    Then the located element has the "href" attribute "index.html"

    Examples:
      | type              | value                                |
      | link text         | Back to the practice site home page  |
      | partial link text | practice site home                   |

  Scenario: Locate a field relative to another with a Selenium 4 relative locator
    When the user locates the input below the Email field with a relative locator
    Then the located element has the "id" attribute "phone"
