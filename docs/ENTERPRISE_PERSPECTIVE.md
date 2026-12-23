# Enterprise perspective

For each significant module: why enterprises use the approach, when not to, the trade-offs, and what to watch for at scale.

## Bundled practice site (`PracticeSite`, `practice-site/`)

- **Why:** hermetic tests. No dependency on public demo sites that go down, change markup or block CI. Companies do the same with test environments, mock servers and seeded data.
- **When not to:** end-to-end checks of the real product. Keep a small live suite (here `@ui`) for that.
- **Advantages:** fast, deterministic, offline, safe to run on every pull request.
- **Disadvantages:** simpler than real applications; must be kept in step with what the lessons teach.
- **Scalability and maintainability:** static files, no server code beyond the JDK's `SimpleFileServer`.
- **Performance:** milliseconds per page load.
- **Security:** listens only on loopback unless a Docker browser needs it.

## Page Object Model with `BasePage`

- **Why:** locators change often; keeping them in one class per page limits the blast radius of a UI change.
- **When not to:** throwaway spikes or a single smoke test.
- **Advantages:** readable steps, reuse, one place for waits.
- **Disadvantages:** more classes; risk of very large page classes. Split into components when a widget repeats.
- **Maintainability:** page objects return data and never assert, so positive and negative tests share them.

## Dependency injection (`TestContext` with PicoContainer)

- **Why:** shared state per scenario without statics, which is essential for parallel runs.
- **When not to:** a handful of scenarios in one step class.
- **Trade-off:** one more concept for beginners, against a whole class of cross-test bugs removed.
- **Alternatives:** Spring or Guice integrations when the company already uses them.

## Driver management (`DriverManager`, `ThreadLocal`, local or remote)

- **Why:** one browser per thread, the same options locally and on a Grid, and Selenium Manager instead of hand-managed drivers.
- **When not to:** never use a static shared driver in a parallel suite.
- **Scalability:** `remote.url` points at Docker Grid, Kubernetes Grid or a cloud vendor without code changes.
- **Security:** cloud vendor credentials belong in environment variables or the Grid URL from a secret store, never in code.

## Configuration (`FrameworkConfig`, `LocalEnvironment`)

- **Why:** one immutable object, overridable per environment by system property or environment variable, which is how CI servers pass settings.
- **Security:** secrets never sit in `config.properties`; `.env.local` is ignored by git; values are never logged.
- **Trade-off:** a record is simple and safe, but every new setting touches the record and its loader.

## Parallel execution and Selenium Grid

- **Why:** wall-clock time. Large regression suites are only practical in parallel.
- **When not to:** scenarios that share mutable test data (accounts, orders) without isolation.
- **Disadvantages:** more memory and CPU; harder-to-read interleaved logs (use reports instead).
- **Performance:** thread count should not exceed Grid slots.

## Reporting (Cucumber reports, Allure) and rerun

- **Why:** CI dashboards read JUnit XML; people read HTML; Allure keeps history and trends.
- **Rerun instead of retry:** visible second runs keep flaky tests on the radar. Silent automatic retries make dashboards green while real problems grow.
- **Security:** failure screenshots can show data; on real systems keep reports in access-controlled storage.

## CI/CD (GitHub Actions)

- **Why:** every pull request proves the framework still builds and every lesson still passes on three browsers and a Grid.
- **Security:** read-only token, secrets only in the manual live job, no billable AI key in CI.
- **Maintainability:** actions and images pinned and updated by Dependabot.

## AI-assisted Gherkin drafting

- **Why:** faster first drafts of scenarios from stories.
- **When not to:** as a replacement for review, or with confidential requirements unless the company's AI policy allows that service.
- **Risks:** non-deterministic output, cost, prompt injection, data leakage. The example is opt-in, treats input as untrusted, and never logs the key.
