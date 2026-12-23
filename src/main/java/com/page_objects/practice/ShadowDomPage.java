package com.page_objects.practice;

import com.page_objects.BasePage;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;

/**
 * Selenium 4's {@code getShadowRoot()} reaches inside an open shadow root. Inside it, only
 * CSS selectors work; XPath does not cross the shadow boundary.
 */
public final class ShadowDomPage extends BasePage {
    public ShadowDomPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public String userName() {
        return shadowRoot().findElement(By.cssSelector(".name")).getText();
    }

    public String followAndReadStatus() {
        shadowRoot().findElement(By.cssSelector(".follow")).click();
        return shadowRoot().findElement(By.cssSelector(".status")).getText();
    }

    private SearchContext shadowRoot() {
        return visible(By.id("badge")).getShadowRoot();
    }
}
