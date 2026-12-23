@lab @tables
Feature: HTML tables
  Read a whole table into rows keyed by column header, then compare it with a Gherkin data table.

  Background:
    Given the practice page "tables.html" is open

  Scenario: The whole table matches
    Then the employees table contains exactly:
      | Name           | Department  | Location  |
      | John Smith     | Leadership  | London    |
      | Linda Anderson | Quality     | Austin    |
      | Priya Raman    | Quality     | Chennai   |
      | Arun Kumar     | Engineering | Bengaluru |

  Scenario: Look up one cell and count rows
    Then the "Location" of "Priya Raman" is "Chennai"
    And 2 employees work in "Quality"
