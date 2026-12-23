# Interview guide 6: Execution, reporting and CI/CD

Covers roadmap steps 19 to 23. Read with `docker-compose.yml`, `.github/workflows/ci.yml`, `DriverManager` and `scripts/`.

## Beginner

1. **Which reports does this project produce?** Cucumber HTML, JSON and JUnit XML in `target/cucumber/`, Allure results in `target/allure-results/`, and Surefire reports.
2. **What is headless mode?** The browser runs without a visible window. It is the default here (`headless=true`) because CI machines have no display.
3. **How do you run only smoke tests?** `mvn verify -Plab -Dcucumber.filter.tags="@smoke"`.
4. **What is Selenium Grid?** A hub that receives WebDriver sessions and hands them to browser nodes, possibly on other machines or containers.

## Intermediate

1. **How does parallel execution work here?** The JUnit Platform runs scenarios on a fixed thread pool (`-Dcucumber.parallel=true -Dcucumber.threads=4`). Each thread has its own browser through `ThreadLocal<WebDriver>` and its own `TestContext`.
2. **How do you switch between local and Grid runs?** Set `remote.url`. `DriverManager` builds the same browser options and creates a `RemoteWebDriver` instead of a local driver.
3. **Why does a Grid browser need `host.docker.internal`?** Inside a container, `127.0.0.1` is the container itself. `host.docker.internal` points back to the machine running the tests and the practice site.
4. **How do uploads work on a remote browser?** `LocalFileDetector` streams the local file to the node; without it the node looks for a path that only exists on your machine.
5. **What does the CI workflow run?** Offline checks, then browser lessons in parallel on Chrome, Firefox and Edge, then the same lessons through a `selenium/standalone-chrome` service container. A manual job runs the live OrangeHRM scenario with secrets.

## Advanced

1. **Retry or rerun?** Automatic retries hide flakiness. This project writes failed scenarios to `target/rerun.txt` and re-runs them deliberately with a script; a pass on re-run marks a test to fix.
2. **How would you scale to hundreds of browsers?** Selenium Grid on Kubernetes with autoscaling nodes (for example KEDA), or a cloud vendor through the same `remote.url`. Shard suites by tag across CI jobs.
3. **Why pin Docker image tags?** `latest` changes without notice and breaks builds. Pinned tags matching the Selenium client version plus Dependabot give controlled upgrades.
4. **How do you keep CI secure?** Read-only `GITHUB_TOKEN`, secrets only in the jobs that need them, no secrets for pull requests from forks, and no billable API keys in CI.

## Real enterprise scenarios

- A nightly regression takes three hours in series. Parallel threads plus a Grid with eight nodes bring it under 30 minutes.
- A bug appears only in Firefox. The browser matrix catches it on the pull request instead of in production.
- A test passes on re-run once a week. Its rerun history in Allure shows it as flaky; the team fixes the wait instead of adding retries.

## Common mistakes

- Static drivers in parallel runs, causing sessions to cross between tests.
- Running a Grid with more parallel threads than node slots, which queues sessions and times out.
- Uploading only reports that pass; always upload with `if: always()`.

## Best practices and trade-offs

- One command per environment, set by profiles and properties rather than code changes.
- Keep a fast offline stage before slow browser stages.
- Trade-off: more parallel threads mean faster runs but more memory and more risk from shared test data.

## Official documentation

- Cucumber parallel execution: https://cucumber.io/docs/guides/parallel-execution/
- Selenium Grid: https://www.selenium.dev/documentation/grid/
- docker-selenium: https://github.com/SeleniumHQ/docker-selenium
- Allure for Cucumber-JVM: https://allurereport.org/docs/cucumberjvm/
- GitHub Actions service containers: https://docs.github.com/en/actions/use-cases-and-examples/using-containerized-services/about-service-containers
