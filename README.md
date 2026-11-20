# UI Automation Cucumber Framework

[![CI](https://github.com/logeshlodi/ui_automation_cucumber/actions/workflows/ci.yml/badge.svg)](https://github.com/logeshlodi/ui_automation_cucumber/actions/workflows/ci.yml)

A modern Java UI automation starter built with [Selenium](https://www.selenium.dev/), [Cucumber-JVM](https://cucumber.io/docs/installation/java/), the JUnit Platform, Maven, and an optional [OpenAI Java SDK](https://github.com/openai/openai-java) workflow for AI-assisted Gherkin drafting.

## What is included

- Java 25 compilation, Selenium Manager, and isolated browser sessions through `ThreadLocal<WebDriver>`
- Cucumber 8 on the JUnit Platform instead of deprecated JUnit 4 runners
- Built-in Cucumber HTML, JSON, JUnit XML, and rerun-file reporting
- A default offline framework suite that is safe for pull requests
- An opt-in live OrangeHRM login scenario, with secrets supplied only at runtime
- An opt-in AI Gherkin drafting scenario that uses the Responses API only when explicitly selected
- GitHub Actions CI, report artifacts, and Dependabot for Maven and workflow updates

## Prerequisites

- JDK 25 or later
- Maven 3.9 or later
- Chrome, Edge, or Firefox for the `ui` profile

## Quick start

Clone the repository and run the deterministic framework checks:

```powershell
git clone https://github.com/logeshlodi/ui_automation_cucumber.git
cd ui_automation_cucumber
mvn --batch-mode --no-transfer-progress verify
```

The default profile runs the offline `@framework` scenarios only. Reports are written to `target/cucumber/` and `target/surefire-reports/`.

## Run live UI tests

The browser scenario is intentionally opt-in. Configure the target credentials as environment variables or place them in an ignored `.env.local` file based on [`.env.example`](.env.example).

```powershell
$env:ORANGEHRM_USERNAME = "your-user"
$env:ORANGEHRM_PASSWORD = "your-password"
mvn --batch-mode --no-transfer-progress verify -Pui
```

Useful overrides:

```powershell
mvn verify -Pui -Dbrowser=firefox -Dheadless=false
mvn verify -Pui -Dapp.url=https://your-environment.example/login
```

The supported browser values are `chrome`, `edge`, and `firefox`. Selenium Manager obtains the appropriate driver automatically.

## AI-assisted Gherkin drafting

The `ai` profile turns acceptance criteria in a Cucumber Doc String into a Gherkin draft through the OpenAI Responses API. It is never run by default or in CI, because it makes a billable external API call.

```powershell
# Store OPENAI_API_KEY in .env.local or export it in the shell.
mvn --batch-mode --no-transfer-progress verify -Pai
```

`OPENAI_MODEL` is optional; the default is `gpt-5-mini`. The implementation keeps the key out of logs and treats acceptance criteria as untrusted text. Do not commit `.env.local`.

## Cucumber examples in this repository

| Topic | Example |
| --- | --- |
| Tags and profile selection | `@framework`, `@ui`, and `@ai` |
| Scenario Outline | `Framework_Configuration.feature` |
| Background | `Login.feature` |
| Doc String | `Ai_Gherkin_Drafting.feature` |
| Hooks and failure attachments | `UiHooks` |
| Cucumber reporting and reruns | `cucumber.properties` |

Run a tag expression without changing the POM:

```powershell
mvn verify -Dcucumber.filter.tags="@framework and @smoke"
```

## GitHub Actions

The [`CI`](.github/workflows/ci.yml) workflow runs the offline suite on pushes and pull requests with Java 25 and a cached Maven repository. It uploads Cucumber and Surefire reports even when the build fails.

The live browser job is manual. Before dispatching it with `run_ui=true`, create these repository secrets:

- `ORANGEHRM_USERNAME`
- `ORANGEHRM_PASSWORD`

AI credentials are deliberately not used by GitHub Actions. The workflow has read-only repository permissions.

## Project layout

```text
src/
├── main/
│   ├── java/com/ai/                 # Optional OpenAI-backed Gherkin drafting
│   ├── java/com/config/             # Configuration and safe local env resolution
│   ├── java/com/page_objects/       # Browser page objects
│   └── java/com/webdriver/manager/  # Thread-local browser lifecycle
└── test/
    ├── java/com/runner/             # JUnit Platform Cucumber suite
    ├── java/com/steps/              # Hooks and step definitions
    └── resources/features/          # Gherkin features
```

## Maintaining dependencies

Dependabot checks Maven dependencies and GitHub Actions weekly. Review its pull requests together with the CI artifacts before merging. The dependency versions in `pom.xml` are the source of truth.

## License

No license has been declared for this repository yet. Add one before redistributing or accepting external contributions.
