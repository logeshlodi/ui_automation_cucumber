package com.page_objects;

import com.utilities.DropdownStrategy;
import com.utilities.JavaScriptActions;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Shared behaviour for every page object: explicit waits, safe clicks and typing.
 *
 * <p>Page objects receive the driver through their constructor instead of reaching for a
 * global singleton. That keeps them usable from parallel threads and easy to unit test.
 */
public abstract class BasePage {
    protected final WebDriver driver;
    private final WebDriverWait wait;
    private final boolean highlight;

    protected BasePage(WebDriver driver, Duration timeout) {
        this(driver, timeout, false);
    }

    protected BasePage(WebDriver driver, Duration timeout, boolean highlight) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, timeout);
        this.highlight = highlight;
    }

    protected WebElement visible(By locator) {
        return highlighted(wait.until(ExpectedConditions.visibilityOfElementLocated(locator)));
    }

    protected void click(By locator) {
        highlighted(wait.until(ExpectedConditions.elementToBeClickable(locator))).click();
    }

    protected void type(By locator, String text) {
        WebElement field = visible(locator);
        field.clear();
        field.sendKeys(text);
    }

    protected void select(By locator, DropdownStrategy strategy, String option) {
        strategy.select(new Select(visible(locator)), option);
    }

    protected String textOf(By locator) {
        return visible(locator).getText().strip();
    }

    private WebElement highlighted(WebElement element) {
        if (highlight) {
            JavaScriptActions.highlight(driver, element);
        }
        return element;
    }
}
