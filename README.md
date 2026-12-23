# UI Automation Cucumber Learning Lab

[![CI](https://github.com/logeshlodi/ui_automation_cucumber/actions/workflows/ci.yml/badge.svg)](https://github.com/logeshlodi/ui_automation_cucumber/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-25-blue)
![Selenium](https://img.shields.io/badge/Selenium-4.55-green)
![Cucumber](https://img.shields.io/badge/Cucumber-8.1-brightgreen)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

A Java, Selenium and Cucumber learning repository that goes from first install to an enterprise-style framework, with runnable lessons, interview preparation and current practices. Every browser lesson runs against a small practice site that the test run serves locally, so the examples work offline and in CI.

## Learning objectives

By working through this repository you will be able to:

- write readable Gherkin and thin, asserting step definitions;
- locate, wait for and interact with every common kind of web element;
- structure a framework with page objects, dependency injection and immutable configuration;
- run suites in parallel, across browsers and on Selenium Grid, and read the reports;
- explain the trade-offs behind each choice in an interview.

Start with the [learning roadmap](docs/LEARNING_ROADMAP.md).

## Technology stack

| Area | Choice |
| --- | --- |
| Language and build | Java 25, Maven 3.9 (enforced) |
| BDD | Cucumber-JVM 8.1 on the JUnit Platform 6, PicoContainer DI |
| Browser automation | Selenium 4.55 with Selenium Manager; Chrome, Edge, Firefox |
| Assertions | JUnit Jupiter, AssertJ (soft assertions) |
| Reports | Cucumber HTML/JSON/JUnit XML, Allure 3 |
| Remote execution | Selenium Grid 4 via Docker Compose |
| CI | GitHub Actions; Dependabot for Maven, Actions and Docker images |
| Optional AI | OpenAI Java SDK 5 (Responses API) for Gherkin drafts |

## Architecture

```mermaid
flowchart LR
  F[Feature files<br/>numbered by topic] --> S[Step definitions]
  S -->|constructor injection| C[TestContext<br/>one per scenario]
  S --> P[Page objects<br/>extend BasePage]
  C --> D[DriverManager<br/>ThreadLocal WebDriver]
  P --> D
  D -->|remote.url unset| L[Local Chrome / Edge / Firefox]
  D -->|remote.url set| G[Selenium Grid]
  L --> W[Practice site<br/>JDK SimpleFileServer]
  G --> W
  D --> O[Live OrangeHRM demo<br/>@ui only]
```

- `FrameworkConfig` resolves settings: `-D` property, then environment variable, then `.env.local`, then `config.properties`.
- `BrowserHooks` starts a browser only for `@lab` and `@ui` scenarios and attaches a screenshot when a step fails.

## Folder structure

```text
.
├── .github/                      # CI workflow, Dependabot, templates, CODEOWNERS
├── docs/                         # Roadmap, setup, enterprise notes, interview guides, reports
├── scripts/                      # rerun-failed.sh / .ps1
├── docker-compose.yml            # Selenium Grid: hub + Chrome, Firefox, Edge nodes
└── src/
    ├── main/java/com/
    │   ├── ai/                   # Optional AI Gherkin drafting
    │   ├── config/               # FrameworkConfig, Browser, LocalEnvironment
    │   ├── page_objects/         # BasePage, OrangeHRM pages, practice/ pages
    │   ├── utilities/            # DropdownStrategy, LocatorType, JavaScriptActions
    │   └── webdriver/manager/    # DriverManager (local or Grid, one browser per thread)
    └── test/
        ├── java/com/runner/      # RunCucumberTest (JUnit Platform suite)
        ├── java/com/steps/       # Step definitions, one class per topic
        ├── java/com/support/     # TestContext, BrowserHooks, PracticeSite
        └── resources/
            ├── features/         # 00_framework ... 24_live_orangehrm, ai/
            ├── practice-site/    # Static HTML pages for every browser lesson
            └── test-data/        # Files used by the upload lesson
```

## Prerequisites

- JDK 25 or later and Maven 3.9 or later
- Chrome, Edge or Firefox for browser lessons
- Docker Desktop, only for Selenium Grid

Full instructions, IDE set-up (IntelliJ, Eclipse, VS Code) and troubleshooting are in [the setup guide](docs/SETUP.md).

## Quick start

```powershell
git clone https://github.com/logeshlodi/ui_automation_cucumber.git
cd ui_automation_cucumber
mvn --batch-mode --no-transfer-progress verify          # offline framework checks
mvn --batch-mode --no-transfer-progress verify -Plab    # every browser lesson
```

## Running tests

| Goal | Command |
| --- | --- |
| Entire browser suite | `mvn verify -Plab` |
| Watch it, with highlighting | `mvn verify -Plab -Dheadless=false -Dhighlight.elements=true` |
| One topic by tag | `mvn verify -Plab -Dcucumber.filter.tags="@frames"` |
| One feature file | `mvn verify -Plab -Dcucumber.features=classpath:features/08_frames/Frames.feature` |
| Another browser | `mvn verify -Plab -Dbrowser=firefox` |
| Parallel | `mvn verify -Plab -Dcucumber.parallel=true -Dcucumber.threads=4` |
| Selenium Grid | `docker compose up -d` then `mvn verify -Plab -Dremote.url=http://localhost:4444 -Dpractice.site.host=host.docker.internal` |
| Re-run failures | `.\scripts\rerun-failed.ps1 -Plab` or `scripts/rerun-failed.sh -Plab` |
| Live OrangeHRM | `mvn verify -Pui` with `ORANGEHRM_USERNAME` and `ORANGEHRM_PASSWORD` set |
| AI drafting (billable) | `mvn verify -Pai` with `OPENAI_API_KEY` set |

### Profiles and tags

| Profile | Tags run | Needs |
| --- | --- | --- |
| (default) | `@framework` | Nothing |
| `lab` | `@framework` and `@lab` | A local browser or a Grid |
| `ui` | `@ui` | Internet and OrangeHRM credentials |
| `ai` | `@ai` | `OPENAI_API_KEY`; makes a paid API call |

## Lessons

| # | Topic | Feature |
| --- | --- | --- |
| 00 | Configuration and Scenario Outlines (offline) | `00_framework/Framework_Configuration.feature` |
| 04 | Locators, including relative locators | `04_locators/Locators.feature` |
| 05 | Soft assertions | `05_assertions/Soft_Assertions.feature` |
| 06 | Explicit waits | `06_waits/Pending_Timesheet.feature` |
| 07 | Mouse and keyboard actions | `07_actions/Mouse_And_Keyboard_Actions.feature` |
| 08 | Frames | `08_frames/Frames.feature` |
| 09 | Windows and tabs | `09_windows/Windows_And_Tabs.feature` |
| 10 | Alerts | `10_alerts/Alerts.feature` |
| 11 | JavaScript execution | `11_javascript/JavaScript_Execution.feature` |
| 12 | Shadow DOM | `12_shadow_dom/Shadow_DOM.feature` |
| 13 | Tables | `13_tables/Tables.feature` |
| 14 | Forms and drop-downs | `14_forms_dropdowns/Directory_Search.feature` |
| 15 | Upload and download | `15_upload_download/Upload_And_Download.feature` |
| 16 | Data-driven tests | `16_data_driven/Registration.feature` |
| 24 | Live application with secrets | `24_live_orangehrm/OrangeHRM_Login.feature` |
| AI | AI-assisted Gherkin drafting | `ai/Ai_Gherkin_Drafting.feature` |

Lessons 06 and 14 are the original "Verify pending timesheet" and "Verify CEO name" scenarios, moved to the practice site and given real assertions.

## Reports

| Report | Location | Open with |
| --- | --- | --- |
| Cucumber HTML | `target/cucumber/cucumber.html` | A browser |
| Allure | `target/allure-results/` | `mvn allure:report` (writes `target/site/allure-maven-plugin/index.html`) or `mvn allure:serve` |
| JUnit XML, JSON | `target/cucumber/`, `target/surefire-reports/` | CI servers such as Jenkins or Azure DevOps |
| Failed scenarios | `target/rerun.txt` | `scripts/rerun-failed.*` |

## Configuration

| Setting | Default | Override |
| --- | --- | --- |
| `browser` | `chrome` | `-Dbrowser=edge` or `BROWSER=edge` |
| `headless` | `true` | `-Dheadless=false` |
| `timeout.seconds` | `20` | `-Dtimeout.seconds=30` |
| `highlight.elements` | `false` | `-Dhighlight.elements=true` |
| `remote.url` | unset (local browser) | `-Dremote.url=http://localhost:4444` |
| `practice.site.host` | `127.0.0.1` | `-Dpractice.site.host=host.docker.internal` for Docker browsers |
| `app.url` | OrangeHRM demo login | `-Dapp.url=...` |
| `ORANGEHRM_USERNAME`, `ORANGEHRM_PASSWORD` | none | Environment, CI secret or `.env.local` |
| `OPENAI_API_KEY`, `OPENAI_MODEL` | none, `gpt-5-mini` | Environment or `.env.local` |

Copy [`.env.example`](.env.example) to `.env.local` for local secrets. It is ignored by git.

## Continuous integration

The [CI workflow](.github/workflows/ci.yml) runs on every push and pull request:

1. **Build and framework checks:** the offline suite.
2. **Browser lessons:** every `@lab` scenario in parallel on Chrome, Firefox and Edge.
3. **Selenium Grid:** the same lessons through a `selenium/standalone-chrome` service container.
4. **Live browser scenario:** manual only (`run_ui=true`), using the `ORANGEHRM_USERNAME` and `ORANGEHRM_PASSWORD` repository secrets.

Reports are uploaded as artifacts even when a job fails. The AI key is never given to CI.

## Best practices this repository follows

- Explicit waits only; implicit wait is zero and there are no sleeps.
- Page objects return data; steps assert.
- No static driver or static scenario state; one browser per thread and one `TestContext` per scenario.
- Secrets only from the environment; nothing secret in code, config or reports.
- Visible reruns instead of silent retries.
- Pinned versions with weekly Dependabot updates.

More in [Enterprise perspective](docs/ENTERPRISE_PERSPECTIVE.md).

## Interview preparation

Seven guides with beginner, intermediate and advanced questions, enterprise scenarios, common mistakes, trade-offs and official references:

1. [Foundations](docs/interview/01-foundations.md)
2. [Cucumber and BDD](docs/interview/02-cucumber-bdd.md)
3. [Selenium core](docs/interview/03-selenium-core.md)
4. [Browser interactions](docs/interview/04-browser-interactions.md)
5. [Framework design](docs/interview/05-framework-design.md)
6. [Execution, reporting and CI/CD](docs/interview/06-execution-ci.md)
7. [AI-assisted testing](docs/interview/07-ai-assisted-testing.md)

## Project documents

- [Learning roadmap](docs/LEARNING_ROADMAP.md)
- [Setup, execution and troubleshooting](docs/SETUP.md)
- [Enterprise perspective](docs/ENTERPRISE_PERSPECTIVE.md)
- [Validation report](docs/VALIDATION_REPORT.md)
- [Migration notes](docs/MIGRATION_NOTES.md)
- [Changelog](CHANGELOG.md)
- [Contributing](CONTRIBUTING.md) and [Security policy](SECURITY.md)

## Future enhancements

- Live OrangeHRM versions of the Directory and Timesheet lessons (custom drop-downs, autocomplete).
- Visual comparison and accessibility checks (axe-core) as optional lessons.
- WebDriver BiDi examples: console logs, network interception, basic authentication.
- Managed downloads on Selenium Grid so the download lesson also runs remotely.

## License

[MIT](LICENSE)
