package com.page_objects.practice;

import com.page_objects.BasePage;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.locators.RelativeLocator;

public final class LocatorsPage extends BasePage {
    private static final By EMAIL = By.id("email");

    public LocatorsPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public WebElement find(By locator) {
        return visible(locator);
    }

    /** Selenium 4 relative locator: the first input element that sits below the Email field. */
    public WebElement inputBelowEmail() {
        visible(EMAIL);
        return driver.findElement(RelativeLocator.with(By.tagName("input")).below(EMAIL));
    }
}
