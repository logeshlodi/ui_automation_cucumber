# Migration notes

What changed for anyone who knew an older version of this repository, and what to do about it.

## From the original framework (before November 2026)

| Before | Now | What to do |
| --- | --- | --- |
| JUnit 4 `@RunWith(Cucumber.class)` runners `TestRunner` and `ReRunner` | JUnit Platform `@Suite` `RunCucumberTest`; rerun through `scripts/rerun-failed.*` | Run with `mvn verify`; select scenarios with tags or `cucumber.features` |
| WebDriverManager `setup()` calls | Selenium Manager (built into Selenium) | Nothing; drivers are resolved automatically |
| Singleton page objects with `PageFactory` and `@FindBy` fields | Page objects built per use, `By` locators, explicit waits in `BasePage` | Pass the driver to the constructor, or use `context.page(SomePage::new)` |
| `CommonUtils` singleton (properties, screenshots, highlight, drop-downs) | `FrameworkConfig`, `BrowserHooks` screenshots, `JavaScriptActions`, `DropdownStrategy` | Use the focused class instead of the catch-all |
| `Constants` static fields loaded from `config.properties`, including the demo password | Immutable `FrameworkConfig`; credentials only from the environment or `.env.local` | Set `ORANGEHRM_USERNAME` and `ORANGEHRM_PASSWORD` |
| Steps that logged a match and passed whatever the page showed | Steps that assert | Expect real failures when results are wrong |
| Extent Reports (Spark and PDF) and Allure 2 for Cucumber 7 | Cucumber HTML/JSON/JUnit XML and Allure for Cucumber 8 | `mvn allure:report` |
| Live OrangeHRM Directory and Timesheet scenarios | The same lessons on the bundled practice site (`14_forms_dropdowns`, `06_waits`) | Run with `-Plab` |
| Opera and Chromium browser options | Chrome, Edge and Firefox | Use `-Dbrowser=chrome|edge|firefox` |

## From the November 2026 version

| Before | Now | What to do |
| --- | --- | --- |
| Default tags `not @ui and not @ai` | Default tags `@framework`; browser lessons need `-Plab` | Add `-Plab` to run browser lessons |
| `UiHooks` in `com.steps` | `BrowserHooks` in `com.support`, for `@lab` and `@ui` | Glue now includes `com.support` |
| Features in one folder | Numbered folders in learning order | Update any IDE run configurations that pointed at old paths |
| `FrameworkConfig` with seven fields | Adds `highlightElements`, `remoteUrl`, `practiceSiteHost` | Code that built the record by hand needs the new fields; use `FrameworkConfig.load()` |
| No licence | MIT licence | None |

## Not carried over, on purpose

- **Extent Reports:** Allure covers the same need with less configuration, and Cucumber's own HTML report needs nothing extra. Extent remains a valid choice; see the ExtentReports_WithPOM repository for that lesson.
- **Azure Application Insights logging, JavaMail and Apache HttpClient dependencies:** they were declared but unused.
- **Committed screenshots, logs and report output:** generated files belong in `target/` and CI artifacts.
