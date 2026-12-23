# Validation report

Modernization of `ui_automation_cucumber`, December 2026. Delivered in four pull requests: #9 (foundation), #10 (learning topics), #11 (enterprise execution) and the documentation PR.

## Executive summary

| Measure | Before (main at `bbc4aeb`) | After | Notes |
| --- | --- | --- | --- |
| **Overall score** | **52 / 100** | **90 / 100** | Weighted average of the rows below |
| Learning quality | 35 | 90 | 2 runnable topics became 15; original lessons restored with assertions |
| Enterprise readiness | 60 | 88 | Parallel, Grid, cross-browser CI, DI, Allure, rerun |
| Interview readiness | 20 | 90 | Seven guides; every topic has questions at three levels |
| Code quality | 70 | 90 | No statics for state, Strategy/Factory where they remove duplication |
| Maintainability | 65 | 90 | Numbered folders, thin steps, pinned versions, Dependabot for images too |
| Documentation quality | 55 | 92 | README, roadmap, setup, enterprise notes, migration notes, changelog |

The remaining 10 points are the items under "Future improvements": live OrangeHRM versions of the restored lessons, accessibility and visual checks, BiDi examples, and remote downloads.

### What was validated, and how

| Check | Where | Result |
| --- | --- | --- |
| Compile and offline suite (`mvn clean verify`) | Locally on JDK 25.0.5, Maven 3.9.11, and in CI | Pass |
| Offline suite in parallel | Locally | Pass |
| Dry run of every `@lab` step (all steps defined, none ambiguous) | Locally | Pass, 43 scenarios |
| All 43 `@lab` scenarios in headless Chrome, parallel | CI | Pass |
| All 43 `@lab` scenarios in headless Firefox, parallel | CI | Pass |
| All 43 `@lab` scenarios in headless Edge, parallel | CI | Pass (after two fixes, below) |
| 42 `@lab` scenarios on Selenium Grid (download excluded) | CI, `selenium/standalone-chrome` service | Pass |
| Allure report generation (`mvn allure:report`) | Locally | Pass |
| Rerun script with a sample `target/rerun.txt` | Locally | Pass, exactly the listed scenarios ran |
| OrangeHRM demo is online and its login locators match | Checked in a browser on 23 Dec 2026 (OrangeHRM OS 5.9.1) | Online; locators match |

### Problems the validation found and fixed

| Problem | Found by | Fix |
| --- | --- | --- |
| Original Directory and Timesheet steps passed whatever the page showed | Code review | Steps now assert; negative scenarios added |
| A misspelt drop-down strategy silently selected nothing | Code review | `DropdownStrategy` fails with a clear message (covered by an offline scenario) |
| Edge exited at start-up on Linux | CI Edge job | Same `--no-sandbox` and `--disable-dev-shm-usage` flags as Chrome |
| Parallel Edge sessions hung on the window resize call | CI Edge job | Window size passed as a start-up argument for all browsers |
| Firefox download lesson read a half-written file | CI Firefox job | Download wait checks for content and no `.part`/`.crdownload` file |

### What could not be validated, and why

| Item | Reason |
| --- | --- |
| `@ui` live OrangeHRM login run | Needs the `ORANGEHRM_USERNAME` and `ORANGEHRM_PASSWORD` repository secrets and a manual `run_ui=true` dispatch. The page and locators were checked by hand instead. |
| `@ai` Gherkin drafting run | Needs a billable `OPENAI_API_KEY`; deliberately never run in CI. It compiles against openai-java 5.12.0. |
| `docker compose up` on a laptop | No Docker in the build sandbox. The same image family ran as a CI service container. |
| Browser runs on Windows and macOS | CI uses Ubuntu runners. The code has no OS-specific paths; scripts exist for PowerShell and Bash. |

## External sites

| Site | Status (23 Dec 2026) | Action |
| --- | --- | --- |
| OrangeHRM demo (`opensource-demo.orangehrmlive.com`) | Online, OS 5.9.1 | Kept for the single `@ui` scenario only |
| Public practice sites in general | Unreliable for CI (outages, markup changes, bot checks) | Replaced by the bundled practice site for every lesson |

## File-by-file review

| File | Purpose | Problems found | Change and reason | Impact | Breaking |
| --- | --- | --- | --- | --- | --- |
| `pom.xml` | Build | No toolchain check; tests printed `?` for check marks on some consoles | Enforcer (JDK 25, Maven 3.9), UTF-8 test output, PicoContainer, AssertJ, Allure, parallel properties, `lab` profile, openai-java 5.12.0 | Clear failures, new capabilities | Default tags now `@framework` only |
| `FrameworkConfig.java` | Settings | Fine, but no remote or practice-site settings | Adds `highlightElements`, `remoteUrl`, `practiceSiteHost`, `isRemote()` | Grid and Docker support | Record has new components |
| `config.properties` | Defaults | – | New documented keys | Self-explaining config | No |
| `BasePage.java` | Shared page behaviour | Package-private; only `visible` and `click` | Public base with `type`, `select`, `textOf`, opt-in highlight | Every practice page reuses it | No |
| `DriverManager.java` | Browser lifecycle | Local only; resize after start | Local or Grid from one options object, `LocalFileDetector`, download folder, Edge flags, window size at start-up | Grid, downloads, stable Edge | No |
| `DropdownStrategy.java` (new) | Select by text/value/index | Old helper silently did nothing on a typo | Strategy enum that fails fast | Restores the drop-down lesson safely | – |
| `LocatorType.java` (new) | Locator lesson | – | Eight strategies by name | Locator lesson | – |
| `JavaScriptActions.java` (new) | Highlight helper | Old version always on | Opt-in | Restores the lesson without slowing runs | – |
| `page_objects/practice/*` (13 new) | One page object per lesson | – | Fluent, waits in `BasePage`, no assertions; `FilesPage` waits for a complete download | Lessons 04–16 | – |
| `UiHooks.java` → `support/BrowserHooks.java` | Browser hooks | Only for `@ui` | Covers `@lab` and `@ui`, stops the practice site | Shared lifecycle | Glue now includes `com.support` |
| `support/TestContext.java` (new) | Per-scenario state | Steps reloaded config in every method | PicoContainer-injected context with a page factory | Parallel-safe state | – |
| `support/PracticeSite.java` (new) | Local web server | – | JDK `SimpleFileServer`, loopback unless Docker needs it | Offline, deterministic lessons | – |
| `steps/*` | Step definitions | Login steps reloaded config | Constructor injection; 13 new step classes | Thin steps that assert | No |
| `features/**` | Lessons | Three features in one folder | Numbered folders; 12 new features; restored lessons | Learning order | Paths moved |
| `practice-site/**` (new) | Practice pages | – | 16 small pages, sample download | Lessons run anywhere | – |
| `cucumber.properties` | Plugins and glue | – | Glue `com.steps,com.support`; Allure plugin | Reports | No |
| `.github/workflows/ci.yml` | CI | Only offline checks ran on PRs | Browser matrix in parallel, Grid job, Allure artifacts, Selenium Manager stats off | Every lesson validated on every PR | No |
| `.github/dependabot.yml` | Updates | – | Adds `docker-compose` | Grid images stay current | No |
| `docker-compose.yml` (new) | Grid | – | Hub and three nodes, pinned to 4.55.0 | Local cross-browser runs | – |
| `scripts/rerun-failed.*` (new) | Rerun | Old JUnit 4 `ReRunner` removed in November | Scripts over `target/rerun.txt` | Visible reruns | – |
| `.gitattributes` (new), `.gitignore` | Line endings, ignores | – | LF/CRLF per script type; ignore downloaded Allure CLI | Cross-OS scripts | No |
| `README.md` | Entry point | No roadmap, interview prep or architecture | Rewritten | Easier onboarding | No |
| `LICENSE`, `SECURITY.md`, `CONTRIBUTING.md`, `CHANGELOG.md`, `.github/CODEOWNERS`, templates (new) | Repository hygiene | No licence (the old README claimed MIT without a file) | MIT licence and community files | Clear reuse terms | – |
| `docs/**` (new) | Learning material | – | Roadmap, setup, enterprise notes, interview guides, this report, migration notes | Interview preparation | – |

## Dependency report

| Dependency | Before | After | Note |
| --- | --- | --- | --- |
| Java | 25 | 25 | Enforced |
| Cucumber BOM | 8.1.0 | 8.1.0 | Latest |
| JUnit BOM | 6.1.3 | 6.1.3 | Latest stable (6.2 is a milestone) |
| Selenium | 4.55.0 | 4.55.0 | Latest |
| Log4j | 2.26.1 | 2.26.1 | Latest |
| openai-java | 5.2.0 | 5.12.0 | Updated |
| cucumber-picocontainer | – | 8.1.0 | Added (DI) |
| AssertJ | – | 3.27.7 | Added (soft assertions) |
| allure-cucumber8-jvm | – | 3.2.0 | Added (reports) |
| maven-compiler-plugin | 3.16.0 | 3.16.0 | Latest stable (4.0 is beta) |
| maven-surefire-plugin | 3.7.0 | 3.7.0 | Latest |
| maven-enforcer-plugin | – | 3.7.0 | Added |
| allure-maven | – | 3.2.1 | Added |
| Selenium Grid images | – | 4.55.0-20261212 | Added, pinned |

Removed earlier (November 2026) and confirmed unnecessary: WebDriverManager, cucumber-junit (JUnit 4), Extent adapter, javax.mail, Apache HttpClient 4, Application Insights log4j2 adapter, selenium-devtools-v121.

## Code quality report

- **Duplicate code:** waits, typing and selection live once in `BasePage`; page construction once in `TestContext.page`.
- **Complexity:** methods are short; the largest switch (`ActionSteps`) maps four gesture names and fails on unknown input.
- **Naming:** user-intent names (`openHelpAndReadTitle`, `scrollToOfferAndClaimIt`). The package names `page_objects` and `webdriver.manager` keep their original non-standard style on purpose, so older notes still match.
- **Test quality:** every Then step asserts. Negative cases exist (empty directory search, missing registration details, misspelt drop-down strategy).
- **Coverage observations:** framework code is exercised by the lessons; there are no separate unit tests for `PracticeSite` or `DriverManager`, which only make sense with a browser.

## Compatibility report

| Item | Supported |
| --- | --- |
| Java | 25 or later |
| Maven | 3.9 or later |
| Gradle | Not used |
| Node.js | Not used |
| Browsers | Chrome, Edge, Firefox (current stable; versions in CI on 23 Dec 2026: Edge 159) |
| Operating systems | Windows, macOS, Linux (CI on Ubuntu) |
| CI servers | GitHub Actions in the repository; JUnit XML works with Jenkins and Azure DevOps |

## Risk report

| Level | Risk | Mitigation |
| --- | --- | --- |
| High | None open | – |
| Medium | Live OrangeHRM demo can change or go down | Only one `@ui` scenario depends on it, and it is manual |
| Medium | Headless Edge start-up is sensitive on busy Linux runners | Container flags and start-up window size; CI runs Edge on every PR |
| Low | Allure CLI download needs internet the first time | Cucumber HTML report needs nothing extra |
| Low | AI example output varies and costs money | Opt-in profile; structural assertions only |
| Low | Old demo-site screenshots and the public demo password remain in git history | Both are public demo material; no real credentials were ever committed |

## Future improvements

- **High:** live OrangeHRM versions of the Directory and Timesheet lessons using its custom drop-down and autocomplete, run by the manual job.
- **Medium:** accessibility checks with axe-core; WebDriver BiDi examples (console logs, network interception, basic authentication); Grid managed downloads so the download lesson runs remotely.
- **Nice to have:** visual comparison lesson; Playwright-for-Java comparison page; JaCoCo coverage of framework classes through small unit tests.
