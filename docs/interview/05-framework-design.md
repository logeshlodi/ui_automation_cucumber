# Interview guide 5: Framework design

Covers roadmap steps 17, 18 and 24. Read with `BasePage`, `TestContext`, `DriverManager`, `FrameworkConfig` and the "Enterprise perspective" document.

## Beginner

1. **What is the Page Object Model?** One class per page or component that hides locators and exposes user-level methods (`directory.selectJobTitle(...).search()`). Tests read like the user's journey and locator changes stay in one place.
2. **What is `BasePage` for?** Shared behaviour every page needs: explicit waits, clicking, typing, selecting, optional highlighting.
3. **Why does each page object take `WebDriver` in its constructor?** Dependency injection. The page does not reach for a global driver, so it works in parallel threads and is easy to test.
4. **What is a fluent API?** Methods that return `this` (or the next page) so calls chain: `registration.fullName(...).track(...).session(...)`.

## Intermediate

1. **Why did the original singleton page objects cause problems?** `LoginPage.getInstance()` kept one instance for the whole run with a driver captured once. It cannot work with two browsers at a time, and a restarted driver leaves stale references.
2. **Which design patterns does this framework use, and where?**
   - Page Object and fluent interface: `page_objects/`
   - Strategy: `DropdownStrategy`, `LocatorType`
   - Factory: `DriverManager.start` (local or remote driver from one options object), `TestContext.page(TablesPage::new)`
   - Dependency injection: PicoContainer and `TestContext`
   - Thread confinement: `ThreadLocal<WebDriver>`
   - Immutable configuration: the `FrameworkConfig` record
3. **Where should assertions live: page objects or steps?** In steps (or tests). Page objects return data; the test decides what is correct. That keeps pages reusable.
4. **Page Object vs Page Component?** A component object models a reusable part (header, table, date picker) used by several pages. Introduce it when the same widget appears on many pages.

## Advanced

1. **How would you add API set-up to UI tests?** Create test data through the API in a `@Before` hook or a Given step, then use the UI only for the behaviour under test. It is faster and less flaky. This repository is UI-only by design; see the RestAssured repositories for API work.
2. **How do you keep a framework maintainable at 1,000+ scenarios?** Thin steps, rich page objects, consistent naming, tags for selection, shared waits in one place, code review of locators, and regular deletion of dead steps found by a dry run.
3. **Where do secrets come from in CI?** CI secret stores injected as environment variables, read through `LocalEnvironment`. Never printed, never in reports. The workflow has read-only permissions.
4. **When is the singleton pattern appropriate?** For stateless, thread-safe helpers or truly global resources. Not for anything holding a browser or per-test state.

## Real enterprise scenarios

- A banking client requires that no credentials appear in logs or reports. Config comes from the environment, `LocalEnvironment` never logs values, and screenshots are only taken on failure.
- Two squads share one framework. Page objects live in `src/main` as a library; each squad adds features and steps without touching driver code.

## Common mistakes

- God page objects with hundreds of methods; split into components.
- Static `WebDriver` fields.
- Assertions inside page objects that make them impossible to reuse for negative tests.

## Best practices and trade-offs

- Introduce a pattern only when it removes duplication or a real risk (the YAGNI rule).
- Keep the learning examples simple; the enterprise pieces sit behind profiles and config.
- Trade-off: dependency injection adds a small concept for beginners but removes a whole class of parallel-run bugs.

## Official documentation

- Page object models: https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/
- Cucumber state and DI: https://cucumber.io/docs/cucumber/state/
- Java records: https://docs.oracle.com/en/java/javase/25/language/records.html
