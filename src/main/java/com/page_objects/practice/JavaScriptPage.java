package com.page_objects.practice;

import com.page_objects.BasePage;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * JavascriptExecutor for the few things WebDriver does not do directly. Prefer real user
 * actions: a JavaScript click skips the checks a user's click goes through (visibility,
 * overlapping elements), so it can pass a test that a real user would fail.
 */
public final class JavaScriptPage extends BasePage {
    private static final By CLAIM_OFFER = By.id("claim-offer");

    public JavaScriptPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public JavaScriptPage scrollToOfferAndClaimIt() {
        WebElement offer = driver.findElement(CLAIM_OFFER);
        js().executeScript("arguments[0].scrollIntoView({block: 'center'});", offer);
        click(CLAIM_OFFER);
        return this;
    }

    public String offerStatus() {
        return textOf(By.id("offer-status"));
    }

    public String valueReadByJavaScript() {
        return (String) js().executeScript("return document.getElementById('readonly-code').value;");
    }

    public String pageTitleReadByJavaScript() {
        return (String) js().executeScript("return document.title;");
    }

    private JavascriptExecutor js() {
        return (JavascriptExecutor) driver;
    }
}
