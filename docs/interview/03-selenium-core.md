# Interview guide 3: Selenium core (locators, assertions, waits)

Covers roadmap steps 4 to 6. Read with `04_locators/`, `05_assertions/`, `06_waits/`, `BasePage`, `LocatorType` and `FilesPage`.

## Beginner

1. **Name the eight locator strategies.**
   id, name, CSS selector, XPath, class name, tag name, link text, partial link text. Selenium 4 adds relative locators (`above`, `below`, `near`, `toLeftOf`, `toRightOf`).
2. **Which locator do you prefer and why?**
   A dedicated test attribute such as `data-testid` through CSS, then id, then name. They are fast and survive layout changes. XPath is for navigating by text or structure.
3. **`findElement` vs `findElements`?**
   `findElement` returns the first match or throws `NoSuchElementException`. `findElements` returns a possibly empty list and never throws, which suits "is it absent?" checks.
4. **What is the difference between an implicit and an explicit wait?**
   An implicit wait applies to every `findElement`. An explicit wait (`WebDriverWait`) waits for one specific condition. This framework sets implicit wait to zero and uses explicit waits only.
5. **Why not `Thread.sleep`?**
   It always waits the full time when the page is fast, and still fails when the page is slower than the sleep.

## Intermediate

1. **Why never mix implicit and explicit waits?**
   The two timeouts can add up in unpredictable ways, for example an explicit wait polling a `findElement` that itself waits.
2. **What does `ExpectedConditions.visibilityOfElementLocated` check that `presenceOfElementLocated` does not?**
   Presence means the element is in the DOM. Visibility also needs it displayed with a non-zero size. Interacting needs visibility or clickability.
3. **What is `FluentWait` for?**
   Waiting on anything, not just the browser, with a custom poll interval and ignored exceptions. `FilesPage` uses it to wait for a downloaded file to appear on disk.
4. **Hard vs soft assertions?**
   A hard assertion stops the test at the first failure. AssertJ `SoftAssertions` (used in `Soft_Assertions.feature`) collects every failure in a block and reports them together, which suits checking many fields on one screen.
5. **What is a `StaleElementReferenceException`?**
   The element you hold was removed or re-rendered. Re-find it through its locator; page objects here store `By` locators, not `WebElement` fields, partly for this reason.

## Advanced

1. **CSS or XPath for performance and stability?**
   CSS is usually faster and more readable; XPath can walk up the tree and match text. Stability depends far more on what the locator anchors to (a test id vs a generated class) than on the syntax.
2. **How do relative locators find elements?**
   They compare element bounding boxes from JavaScript, so they depend on layout and can change between window sizes. Use them for readability, not as a first choice.
3. **How would you write a custom wait condition?**
   A lambda passed to `wait.until(driver -> ...)` returning a non-null value or `true` when done, for example waiting until a table has N rows.
4. **How do you design waits for a single-page app?**
   Wait for the result the user would see (a row, a message), not for spinners to vanish or network to be idle, and keep timeouts in config (`timeout.seconds`).

## Real enterprise scenarios

- A suite passes locally and fails on CI because CI machines are slower. The fix is explicit waits on the right condition, never longer sleeps.
- A front-end team changes generated class names every build. The team agrees on `data-testid` attributes, exactly like `locators.html` shows.

## Common mistakes

- Absolute XPaths such as `/html/body/div[3]/form/input[2]`.
- Caching `WebElement`s in page object fields across page reloads.
- Asserting with `if` statements and log messages, which the original framework did.

## Best practices and trade-offs

- One explicit-wait helper in a base page; page objects call it.
- Keep locators private to the page object.
- Trade-off: soft assertions give a complete picture but can produce confusing follow-on failures if an early value is missing.

## Official documentation

- Locators: https://www.selenium.dev/documentation/webdriver/elements/locators/
- Waits: https://www.selenium.dev/documentation/webdriver/waits/
- AssertJ soft assertions: https://assertj.github.io/doc/#assertj-core-soft-assertions
