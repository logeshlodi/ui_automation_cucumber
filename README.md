# UI Automation Cucumber Framework

[![CI](https://github.com/logeshlodi/ui_automation_cucumber/actions/workflows/ci.yml/badge.svg)](https://github.com/logeshlodi/ui_automation_cucumber/actions/workflows/ci.yml)

A modern Java UI automation starter built with [Selenium](https://www.selenium.dev/), [Cucumber-JVM](https://cucumber.io/docs/installation/java/), the JUnit Platform, Maven, and an optional [OpenAI Java SDK](https://github.com/openai/openai-java) workflow for AI-assisted Gherkin drafting.

## What is included

- Java 25 compilation, Selenium Manager, and isolated browser sessions through `ThreadLocal<WebDriver>`
- Cucumber 8 on the JUnit Platform instead of deprecated JUnit 4 runners
- Built-in Cucumber HTML, JSON, JUnit XML, and rerun-file reporting
- A default offline framework suite that is safe for pull requests
- Browser lessons (`-Plab`) that run against a bundled practice site served locally, so they work offline and in CI
- PicoContainer dependency injection, so step classes share one `TestContext` per scenario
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

## Run the browser lessons (practice site)

The `lab` profile starts a small HTTP server on a free local port (the JDK's built-in `SimpleFileServer`) that serves `src/test/resources/practice-site/`, then runs every `@lab` scenario against it. It needs Chrome, Edge or Firefox installed, but no internet connection and no credentials.

```powershell
mvn --batch-mode --no-transfer-progress verify -Plab
mvn verify -Plab -Dbrowser=firefox -Dheadless=false -Dhighlight.elements=true
```

`highlight.elements=true` outlines each element before Selenium uses it, which helps while you watch a headed run.

| # | Lesson | Feature | What it teaches |
| --- | --- | --- | --- |
| 04 | Locators | `04_locators/Locators.feature` | id, name, CSS, XPath, class, tag, link text, relative locators |
| 05 | Assertions | `05_assertions/Soft_Assertions.feature` | AssertJ soft assertions across one screen |
| 06 | Explicit waits | `06_waits/Pending_Timesheet.feature` | Waiting for a delayed result instead of sleeping |
| 07 | Actions | `07_actions/Mouse_And_Keyboard_Actions.feature` | Hover, double-click, right-click, keyboard chords, drag and drop |
| 08 | Frames | `08_frames/Frames.feature` | Switch by id, name and element; nested frames; back to the page |
| 09 | Windows | `09_windows/Windows_And_Tabs.feature` | Window handles, new tabs, returning to the original |
| 10 | Alerts | `10_alerts/Alerts.feature` | alert, confirm and prompt dialogs |
| 11 | JavaScript | `11_javascript/JavaScript_Execution.feature` | Scrolling and reading values with JavascriptExecutor |
| 12 | Shadow DOM | `12_shadow_dom/Shadow_DOM.feature` | `getShadowRoot()` and CSS inside a web component |
| 13 | Tables | `13_tables/Tables.feature` | Reading a table into rows and comparing with a data table |
| 14 | Forms and drop-downs | `14_forms_dropdowns/Directory_Search.feature` | `Select` by visible text, value and index (Strategy pattern) |
| 15 | Upload and download | `15_upload_download/Upload_And_Download.feature` | `sendKeys` to a file input; browser download folder |
| 16 | Data-driven tests | `16_data_driven/Registration.feature` | Data tables, Scenario Outlines and named Examples blocks |

The numbers follow the learning roadmap, so gaps (01 to 03 cover installation, setup and basics in the docs) are intentional.

Lessons 06 and 14 restore the original "Verify CEO name" and "Verify pending timesheet" scenarios, which were removed in November 2026. They now assert their results; the original versions only logged a mismatch and passed.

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

## Enterprise execution

### Parallel scenarios

Each scenario gets its own browser through `ThreadLocal<WebDriver>` and its own `TestContext` through PicoContainer, so scenarios can run side by side:

```powershell
mvn verify -Plab -Dcucumber.parallel=true -Dcucumber.threads=4
```

### Cross-browser and Selenium Grid

`docker-compose.yml` starts a Selenium Grid 4 hub with Chrome, Firefox and Edge nodes. Point the run at it with `remote.url`; the practice site is then reached through `host.docker.internal`:

```powershell
docker compose up -d
mvn verify -Plab -Dremote.url=http://localhost:4444 -Dpractice.site.host=host.docker.internal -Dbrowser=firefox
docker compose down
```

The Grid console is at http://localhost:4444/ui. Uploads work remotely through Selenium's `LocalFileDetector`. The download lesson is tagged `@local-browser`, because a remote browser saves files on the Grid node, not on your machine.

### Reports

Every run writes three kinds of report:

| Report | Where | How to open |
| --- | --- | --- |
| Cucumber HTML | `target/cucumber/cucumber.html` | Open in a browser |
| Allure | `target/allure-results/` | `mvn allure:report` (writes `target/site/allure-maven-plugin/index.html`) or `mvn allure:serve` |
| JUnit XML and JSON | `target/cucumber/`, `target/surefire-reports/` | Read by CI servers such as Jenkins and Azure DevOps |

### Re-running failed scenarios

Cucumber's rerun plugin lists failed scenarios in `target/rerun.txt`. Re-run just those, with the same profile as the first run:

```powershell
.\scripts\rerun-failed.ps1 -Plab
```

```bash
scripts/rerun-failed.sh -Plab
```

This is a deliberate, visible second run. The framework does not retry failures automatically, because silent retries hide flaky tests instead of fixing them.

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
| Tags and profile selection | `@framework`, `@lab`, `@ui`, and `@ai` |
| Scenario Outline | `Framework_Configuration.feature`, `Directory_Search.feature` |
| Background | `OrangeHRM_Login.feature`, `Pending_Timesheet.feature` |
| Dependency injection | `TestContext` with `cucumber-picocontainer` |
| Doc String | `Ai_Gherkin_Drafting.feature` |
| Hooks and failure attachments | `BrowserHooks` |
| Cucumber reporting and reruns | `cucumber.properties` |

Run a tag expression without changing the POM:

```powershell
mvn verify -Dcucumber.filter.tags="@framework and @smoke"
```

## GitHub Actions

The [`CI`](.github/workflows/ci.yml) workflow runs on every push and pull request with Java 25 and a cached Maven repository:

1. **Build and framework checks:** the offline `@framework` suite.
2. **Browser lessons:** every `@lab` scenario in parallel, once each in headless Chrome, Firefox and Edge.
3. **Selenium Grid:** the same lessons through a `selenium/standalone-chrome` service container.

Cucumber, Allure and Surefire reports are uploaded even when the build fails.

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
│   ├── java/com/page_objects/       # Page objects (OrangeHRM) and practice/ pages
│   ├── java/com/utilities/          # Drop-down strategies and JavaScript helpers
│   └── java/com/webdriver/manager/  # Thread-local browser lifecycle
└── test/
    ├── java/com/runner/             # JUnit Platform Cucumber suite
    ├── java/com/steps/              # Step definitions
    ├── java/com/support/            # TestContext, browser hooks, practice-site server
    ├── resources/features/          # Gherkin features, numbered in learning order
    └── resources/practice-site/     # Static pages the @lab lessons run against
```

## Maintaining dependencies

Dependabot checks Maven dependencies and GitHub Actions weekly. Review its pull requests together with the CI artifacts before merging. The dependency versions in `pom.xml` are the source of truth.

## License

No license has been declared for this repository yet. Add one before redistributing or accepting external contributions.
