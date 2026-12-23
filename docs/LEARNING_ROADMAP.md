# Learning roadmap

Work through the stages in order. Each step names where to look in this repository and which interview guide goes with it. Steps marked *docs* are covered in writing rather than by a scenario.

| # | Topic | Where in the repository | Interview guide |
| --- | --- | --- | --- |
| 1 | Installation | [Setup guide](SETUP.md): JDK 25, Maven 3.9, a browser, an IDE | [Foundations](interview/01-foundations.md) |
| 2 | Project setup | `pom.xml`, `src/main` vs `src/test`, `cucumber.properties`, `RunCucumberTest` | [Foundations](interview/01-foundations.md) |
| 3 | Basics: Gherkin and BDD | `00_framework/Framework_Configuration.feature`, tags, Background, Scenario Outline | [Cucumber and BDD](interview/02-cucumber-bdd.md) |
| 4 | Locators | `04_locators/Locators.feature`, `LocatorType`, `LocatorsPage` | [Selenium core](interview/03-selenium-core.md) |
| 5 | Assertions | `05_assertions/Soft_Assertions.feature`, AssertJ `SoftAssertions` | [Selenium core](interview/03-selenium-core.md) |
| 6 | Waits | `06_waits/Pending_Timesheet.feature`, `BasePage.visible`, `FluentWait` in `FilesPage` | [Selenium core](interview/03-selenium-core.md) |
| 7 | Actions | `07_actions/Mouse_And_Keyboard_Actions.feature`, `ActionsPage` | [Browser interactions](interview/04-browser-interactions.md) |
| 8 | Frames | `08_frames/Frames.feature`, `FramesPage` | [Browser interactions](interview/04-browser-interactions.md) |
| 9 | Windows | `09_windows/Windows_And_Tabs.feature`, `WindowsPage` | [Browser interactions](interview/04-browser-interactions.md) |
| 10 | Alerts | `10_alerts/Alerts.feature`, `AlertsPage` | [Browser interactions](interview/04-browser-interactions.md) |
| 11 | JavaScript execution | `11_javascript/JavaScript_Execution.feature`, `JavaScriptActions` | [Browser interactions](interview/04-browser-interactions.md) |
| 12 | Shadow DOM | `12_shadow_dom/Shadow_DOM.feature`, `ShadowDomPage` | [Browser interactions](interview/04-browser-interactions.md) |
| 13 | Tables | `13_tables/Tables.feature`, `TablesPage` | [Browser interactions](interview/04-browser-interactions.md) |
| 14 | Forms | `14_forms_dropdowns/Directory_Search.feature`, `16_data_driven/Registration.feature`, `DropdownStrategy` | [Browser interactions](interview/04-browser-interactions.md) |
| 15 | File upload and download | `15_upload_download/Upload_And_Download.feature`, download preferences in `DriverManager` | [Browser interactions](interview/04-browser-interactions.md) |
| 16 | Data-driven testing | `16_data_driven/Registration.feature`: data tables, Scenario Outline, named Examples | [Cucumber and BDD](interview/02-cucumber-bdd.md) |
| 17 | Page Object Model | `BasePage`, `page_objects/practice/`, fluent page methods, `TestContext.page(...)` factory | [Framework design](interview/05-framework-design.md) |
| 18 | API testing | *docs*: this repository is UI-only. See the RestAssured learning repositories for API work | [Framework design](interview/05-framework-design.md) |
| 19 | Reporting | Cucumber HTML/JSON/JUnit XML, Allure (`mvn allure:report`), failure screenshots in `BrowserHooks` | [Execution and CI](interview/06-execution-ci.md) |
| 20 | Parallel execution | `-Dcucumber.parallel=true`, `ThreadLocal<WebDriver>`, PicoContainer per scenario | [Execution and CI](interview/06-execution-ci.md) |
| 21 | Docker | `docker-compose.yml` | [Execution and CI](interview/06-execution-ci.md) |
| 22 | Selenium Grid | `remote.url`, `RemoteWebDriver`, `LocalFileDetector`, the Grid CI job | [Execution and CI](interview/06-execution-ci.md) |
| 23 | CI/CD | `.github/workflows/ci.yml`: offline checks, browser matrix, Grid job, manual live job | [Execution and CI](interview/06-execution-ci.md) |
| 24 | Enterprise framework | `24_live_orangehrm/OrangeHRM_Login.feature`, secrets through the environment, profiles | [Framework design](interview/05-framework-design.md) |
| 25 | Best practices | [Enterprise perspective](ENTERPRISE_PERSPECTIVE.md) | All guides, "Best practices" sections |
| 26 | Interview questions | [docs/interview](interview/) | |
| 27 | Real-world scenarios | "Real enterprise scenarios" in each interview guide; `ai/Ai_Gherkin_Drafting.feature` | [AI-assisted testing](interview/07-ai-assisted-testing.md) |

## Suggested pace

- **Week 1:** steps 1 to 6. Run `mvn verify`, then `mvn verify -Plab -Dheadless=false -Dhighlight.elements=true` and watch each lesson.
- **Week 2:** steps 7 to 16. For each lesson, break the page object on purpose and read the failure.
- **Week 3:** steps 17 to 24. Run in parallel, start the Grid with Docker, open an Allure report, read the CI workflow line by line.
- **Week 4:** steps 25 to 27. Answer every interview question aloud without looking, then check yourself.
