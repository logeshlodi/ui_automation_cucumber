@lab @files
Feature: File upload and download

  Background:
    Given the practice page "files.html" is open

  Scenario: Upload a file by typing its path into the file input
    When the user uploads the test data file "upload-sample.csv"
    Then the page confirms "Selected: upload-sample.csv"

  # Downloads land on the machine running the browser. On a Selenium Grid node that is not
  # this machine, so the Grid CI job leaves this scenario out with the @local-browser tag.
  @local-browser
  Scenario: Download a file and check its contents
    When the user downloads "sample-report.txt"
    Then the downloaded file contains "Status: PASSED"
