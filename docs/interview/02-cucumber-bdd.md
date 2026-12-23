# Interview guide 2: Cucumber and BDD

Covers roadmap steps 3 and 16. Read with `00_framework/`, `14_forms_dropdowns/`, `16_data_driven/` and `cucumber.properties`.

## Beginner

1. **What is BDD, and what is Cucumber's part in it?**
   BDD is a way of agreeing behaviour through concrete examples written with business people. Cucumber runs those examples (Gherkin feature files) as automated tests by matching each step to code.
2. **Name the main Gherkin keywords.**
   Feature, Background, Scenario (or Example), Scenario Outline with Examples, Given, When, Then, And, But, plus tags, Doc Strings and data tables.
3. **What is a step definition?**
   A Java method annotated with `@Given`, `@When` or `@Then` whose Cucumber Expression matches a step's text, for example `the user enters the name as {string}`.
4. **What is the Background used for?**
   Steps shared by every scenario in a feature, such as opening the practice page. Keep it short; long Backgrounds hide what a scenario depends on.
5. **What does a tag do?**
   It labels features or scenarios (`@lab`, `@smoke`) so you can select them with a tag expression such as `@lab and not @wip`.

## Intermediate

1. **Scenario Outline or data table?**
   A Scenario Outline runs the same scenario once per Examples row (see the three drop-down strategies). A data table passes structured data into one step (see the registration table). `Registration.feature` uses both.
2. **What are named Examples blocks for?**
   Grouping rows by intent, such as "Valid registrations" and "Missing details". Reports show the group names.
3. **How do step classes share state?**
   Through dependency injection. `cucumber-picocontainer` creates one `TestContext` per scenario and passes it to every step class constructor that asks for it. Static fields would leak between scenarios and break parallel runs.
4. **Hooks: what runs when?**
   `@Before` and `@After` run around each scenario, `@AfterStep` after each step, `@BeforeAll`/`@AfterAll` once per run. Tag expressions limit them: `@Before("@lab")` starts a browser only for browser lessons.
5. **What is a dry run?**
   `-Dcucumber.execution.dry-run=true` matches every step to a definition without running it. It is a fast check for undefined or ambiguous steps.

## Advanced

1. **What makes a good Gherkin scenario?**
   One behaviour, written in the domain's language, declarative ("the user registers as Priya for Selenium") rather than imperative ("click the third input, type Priya"), with one When and a clear Then.
2. **How do you stop step definitions turning into a mess at scale?**
   Group steps by domain area, keep them thin (call page objects, assert), avoid one-step-per-click, reuse parameter types, and review for duplicates. Large organisations add a step glossary.
3. **How do you re-run only failures?**
   The `rerun` plugin writes `target/rerun.txt`; `scripts/rerun-failed.sh` passes it to `cucumber.features`. Treat a pass on re-run as a flaky test to fix, not as success.
4. **When is Cucumber the wrong tool?**
   When nobody outside the test team reads the feature files. Then Gherkin is an extra layer over plain JUnit tests with no collaboration benefit.

## Real enterprise scenarios

- Product owners review feature files in pull requests; a scenario that reads like a click script gets rewritten in business terms before merge.
- A nightly suite has 600 scenarios. Tags split it into `@smoke` for every commit and the full set nightly, run in parallel on a Grid.

## Common mistakes

- Asserting nothing in a Then step. The original "Verify CEO name" step only logged a match and passed whatever the page showed.
- Sharing state through static fields.
- Copy-pasting near-identical steps instead of using parameters.
- Very long Backgrounds and multi-When scenarios.

## Best practices and trade-offs

- Keep steps thin and page objects rich.
- Use tags for selection, not for logic inside steps.
- Trade-off: Gherkin improves shared understanding but costs an extra layer to maintain.

## Official documentation

- Gherkin reference: https://cucumber.io/docs/gherkin/reference/
- Cucumber Expressions: https://github.com/cucumber/cucumber-expressions
- JUnit Platform engine options: https://github.com/cucumber/cucumber-jvm/tree/main/cucumber-junit-platform-engine
- PicoContainer: https://cucumber.io/docs/cucumber/state/#dependency-injection
