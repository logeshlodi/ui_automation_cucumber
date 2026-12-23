# Interview guide 1: Foundations (installation and project setup)

Covers roadmap steps 1 and 2. Read with [the setup guide](../SETUP.md), `pom.xml` and `RunCucumberTest`.

## Beginner

1. **What is the difference between `src/main` and `src/test` in Maven?**
   `src/main` is code that ships (here: page objects, config, driver management). `src/test` only runs during tests (steps, hooks, runner, features). Test-scoped dependencies such as Cucumber and AssertJ are not on the main classpath.
2. **What does `mvn verify` do that `mvn test` does not?**
   `verify` runs every lifecycle phase up to and including `verify` (compile, test, package, integration-test, verify), and here it also runs the enforcer check. `test` stops after the test phase.
3. **Why does the project pin the JDK version with the enforcer plugin?**
   So someone on JDK 17 gets one clear message ("JDK 25 or later is required") instead of a confusing compiler error.
4. **What is a BOM and why import `cucumber-bom` and `junit-bom`?**
   A Bill of Materials fixes compatible versions for a family of artifacts. You declare Cucumber modules without versions and they always match each other.
5. **Do you still need WebDriverManager?**
   No. Since Selenium 4.6, Selenium Manager finds or downloads the right driver (and browser) automatically. The old framework's `WebDriverManager.chromedriver().setup()` calls were removed for that reason.

## Intermediate

1. **How does Cucumber run on JUnit 5 / JUnit Platform?**
   `RunCucumberTest` is a JUnit Platform `@Suite` that includes the `cucumber` engine and selects the `features` package. Surefire launches the platform, which discovers scenarios as tests. The old `@RunWith(Cucumber.class)` runner was JUnit 4 and is deprecated.
2. **Where do configuration values come from, and in what order?**
   `-D` system property, then environment variable, then `.env.local` (local secrets), then `config.properties`. See `FrameworkConfig` and `LocalEnvironment`.
3. **Why are secrets not in `config.properties`?**
   Anything committed is readable by everyone who can clone the repository, forever, through git history. Secrets come from the environment or a CI secret store at runtime.
4. **What are the Maven profiles here for?**
   They choose the tag expression: default `@framework`, `-Plab` adds browser lessons, `-Pui` the live demo, `-Pai` the AI drafting example.

## Advanced

1. **How would you make the suite build on JDK 21 for a team that cannot upgrade?**
   Lower `maven.compiler.release` and the enforcer range, then check for language features newer than 21. A CI matrix over both JDKs proves it.
2. **Why `useModulePath=false` in Surefire?**
   The project is not a Java module. Without the flag Surefire may put tests on the module path and fail to see test resources.
3. **How do you keep dependency upgrades safe?**
   Dependabot opens grouped PRs weekly, and CI runs the offline suite plus every browser lesson on Chrome, Firefox, Edge and a Grid before anyone merges.

## Real enterprise scenarios

- A new joiner's build fails with "invalid target release: 25". The enforcer turns this into a readable message; the fix is JDK 25 on `JAVA_HOME`.
- Security asks why `log4j-core` is on the classpath. Answer with the version (2.26.1, far past the 2021 Log4Shell fixes) and the weekly Dependabot checks.

## Common mistakes

- Running from an IDE configured with a different JDK than `JAVA_HOME`.
- Putting step definitions under `src/main`, so the glue path no longer finds them.
- Committing `.env.local`, IDE folders or `target/`.

## Best practices and trade-offs

- Pin plugin versions; unpinned plugins change behaviour without warning.
- Use BOMs for library families and explicit versions for single libraries.
- Trade-off: a very new JDK gives modern language features but narrows who can build the project.

## Official documentation

- Maven guides: https://maven.apache.org/guides/
- Cucumber JVM installation: https://cucumber.io/docs/installation/java/
- JUnit Platform Suite engine: https://junit.org/junit5/docs/current/user-guide/#junit-platform-suite-engine
- Selenium Manager: https://www.selenium.dev/documentation/selenium_manager/
