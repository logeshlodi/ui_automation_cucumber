# UI Automation Cucumber Framework

> **Repository:** [`logeshlodi/ui_automation_cucumber`](https://github.com/logeshlodi/ui_automation_cucumber)  
> **Description:** Cucumber Framework Design Pattern

---

## Overview

This repository provides a UI automation framework using [Cucumber](https://cucumber.io/) and follows design patterns suitable for scalable UI testing. It enables behavior-driven development (BDD) through clear acceptance criteria written in Gherkin syntax and achieves functional test automation with Java.

**Tech stack:**
- **Java** (core test automation logic)
- **Cucumber** (BDD test runner and Gherkin support)
- **HTML** (test reports and resources)
- **Gherkin** (feature file syntax for scenarios)

## Features

- BDD approach for easy collaboration between business & QA
- Modular, maintainable page objects & step definitions
- Generates readable HTML reports for test results
- Supports scalable and reusable test scenarios

## Getting Started

### Prerequisites

- [Java JDK 8+](https://adoptopenjdk.net/)
- [Maven](https://maven.apache.org/) or [Gradle](https://gradle.org/)
- [Git](https://git-scm.com/)

### Installation

Clone this repository:

```sh
git clone https://github.com/logeshlodi/ui_automation_cucumber.git
cd ui_automation_cucumber
```

Install dependencies (if using Maven):

```sh
mvn clean install
```

### Running Tests

To execute all Cucumber feature tests and generate HTML reports:

```sh
mvn test
```

Reports will be available in the `target/cucumber-reports` directory.

## Project Structure

```
src/
├── main/
│   └── java/          # Framework code, page objects, utilities
├── test/
│   ├── java/          # Step definitions, hooks
│   └── resources/
│       └── features/  # Gherkin feature files (.feature)
│       └── reports/   # Generated HTML reports
```

## Writing Feature Files

Example Gherkin feature snippet:

```gherkin
Feature: Login functionality

  Scenario: Valid user login
    Given I am on the login page
    When I enter valid credentials
    Then I should be redirected to the dashboard
```

## Customization

- Add your own page objects and step definitions in `src/main/java` and `src/test/java`
- Place new feature files in `src/test/resources/features`
- The reporting output can be configured via the test runner options

## Contribution

Feel free to fork or submit PRs! Issues are welcome for bugs and feature suggestions.

## License

This project is released under the [MIT License](LICENSE).

---

**Built with Java, Cucumber, HTML, and Gherkin — for maintainable, scalable UI automation!**
