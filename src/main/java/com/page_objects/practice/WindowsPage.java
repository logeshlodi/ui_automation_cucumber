package com.page_objects.practice;

import com.page_objects.BasePage;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Window handles: follow a link into a new tab, work there, then return to the original. */
public final class WindowsPage extends BasePage {
    private final WebDriverWait wait;
    private String originalWindow;

    public WindowsPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
        this.wait = new WebDriverWait(driver, timeout);
    }

    public String openHelpAndReadTitle() {
        originalWindow = driver.getWindowHandle();
        click(By.id("open-help"));
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        String helpWindow = driver.getWindowHandles().stream()
                .filter(handle -> !handle.equals(originalWindow))
                .findFirst()
                .orElseThrow();
        driver.switchTo().window(helpWindow);
        return textOf(By.id("help-title"));
    }

    public String closeHelpAndReturn() {
        driver.close();
        driver.switchTo().window(originalWindow);
        return driver.getTitle();
    }

    /** Selenium 4 can open and focus a blank tab directly. */
    public int openBlankTabAndCountWindows() {
        driver.switchTo().newWindow(WindowType.TAB);
        return driver.getWindowHandles().size();
    }
}
