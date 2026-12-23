@lab @files
Feature: File upload and download

  Background:
    Given the practice page "files.html" is open

  Scenario: Upload a file by typing its path into the file input
    When the user uploads the test data file "upload-sample.csv"
    Then the page confirms "Selected: upload-sample.csv"

  Scenario: Download a file and check its contents
    When the user downloads "sample-report.txt"
    Then the downloaded file contains "Status: PASSED"
