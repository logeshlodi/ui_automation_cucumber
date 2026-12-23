package com.utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Small, explicit wrappers around {@link JavascriptExecutor}.
 *
 * <p>The original framework highlighted every element before using it. That is a handy
 * teaching and debugging aid, so it is kept, but it is now opt-in through
 * {@code highlight.elements=true} because it slows runs and changes the page's styling.
 */
public final class JavaScriptActions {
    private JavaScriptActions() {
    }

    public static void highlight(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].style.outline = '3px solid #1a73e8';", element);
    }
}
