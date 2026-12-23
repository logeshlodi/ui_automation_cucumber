# Interview guide 4: Browser interactions

Covers roadmap steps 7 to 15. Read with features `07` to `16` and the page objects in `page_objects/practice/`.

## Beginner

1. **How do you hover over an element?** `new Actions(driver).moveToElement(element).perform()`. `ActionsPage.hoverRevealsLogout` shows it.
2. **How do you select from a native drop-down?** Wrap the `<select>` in Selenium's `Select` and call `selectByVisibleText`, `selectByValue` or `selectByIndex`. `DropdownStrategy` turns these into a Strategy enum.
3. **How do you accept an alert?** Wait for `ExpectedConditions.alertIsPresent()`, then call `accept()`, `dismiss()` or `sendKeys(text)` on the returned `Alert`.
4. **How do you work inside an iframe?** `driver.switchTo().frame(...)` by id or name, index or `WebElement`; `parentFrame()` goes up one level and `defaultContent()` returns to the page.
5. **How do you upload a file?** `sendKeys` the absolute file path into the `<input type="file">`. No dialog is involved.

## Intermediate

1. **How do you switch to a new tab opened by a link?** Remember `getWindowHandle()`, click, wait for `numberOfWindowsToBe(2)`, switch to the handle that is not the original, and switch back after `close()`.
2. **How do you reach elements inside a Shadow DOM?** `host.getShadowRoot()` returns a `SearchContext`; only CSS selectors work inside it, not XPath.
3. **When is `JavascriptExecutor` justified?** Scrolling, reading values or properties the API does not expose, and test-only setup. A JavaScript click is a last resort: it skips the visibility and overlap checks a real click does.
4. **Why does drag and drop sometimes do nothing?** WebDriver's Actions API sends mouse events, but many pages use native HTML5 drag events, which it does not fire. The practice page uses mouse events; for HTML5 drag you need a JavaScript helper or a library that dispatches drag events.
5. **How do you verify a download?** Configure the browser's download folder (see `DriverManager`), click, then wait for the file on disk. On a Grid the file lands on the node, so use Grid's managed downloads or skip it, as `@local-browser` does.
6. **How do you read a table reliably?** Read the header cells once, then map each row's cells by column name, as `TablesPage.rows()` does. Compare with a Gherkin data table.

## Advanced

1. **How would you handle a custom (non-`<select>`) drop-down such as OrangeHRM's?** Click the control, wait for the listbox, click the option by text with an explicit wait. `Select` only works on real `<select>` elements.
2. **Keyboard chords:** `keyDown(Keys.SHIFT).sendKeys("a").keyUp(Keys.SHIFT)` in one `Actions` chain. Always release modifier keys.
3. **Nested frames:** switch from the outside in, one level at a time, and return with `parentFrame()` or `defaultContent()`.
4. **Alerts and headless browsers:** native dialogs work headless; browser-level dialogs (print, basic-auth) are not JavaScript alerts and need other approaches such as credentials in the URL or BiDi.

## Real enterprise scenarios

- A payment page renders the card form in an iframe from a provider. Tests switch into the frame for card fields, then back out to submit.
- SSO opens a login tab. Tests store the original handle, complete login in the new tab, then return.
- A design-system team moves to web components. Locators move to `getShadowRoot()` plus CSS.

## Common mistakes

- Forgetting to switch back from a frame, so later steps fail with `NoSuchElementException`.
- Using a JavaScript click to "fix" a click intercepted by an overlay, hiding a real bug.
- Leaving extra tabs open between scenarios.

## Best practices and trade-offs

- Wrap each interaction in a page object method that names the user's intent.
- Prefer real user gestures; use JavaScript only where the API has no equivalent.
- Trade-off: a practice site is stable and fast but simpler than real apps; the `@ui` OrangeHRM scenario keeps one live example.

## Official documentation

- Actions API: https://www.selenium.dev/documentation/webdriver/actions_api/
- Frames: https://www.selenium.dev/documentation/webdriver/interactions/frames/
- Windows: https://www.selenium.dev/documentation/webdriver/interactions/windows/
- Alerts: https://www.selenium.dev/documentation/webdriver/interactions/alerts/
- Shadow DOM: https://www.selenium.dev/documentation/webdriver/elements/finders/#shadow-dom
- Select lists: https://www.selenium.dev/documentation/webdriver/support_features/select_lists/
