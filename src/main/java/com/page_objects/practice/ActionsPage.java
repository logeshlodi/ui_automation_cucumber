package com.page_objects.practice;

import com.page_objects.BasePage;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

/** Mouse and keyboard gestures through Selenium's {@link Actions} builder (a fluent API). */
public final class ActionsPage extends BasePage {
    private static final By MENU = By.id("menu");
    private static final By LOGOUT = By.id("logout");
    private static final By DOUBLE_CLICK = By.id("double-click-me");
    private static final By RIGHT_CLICK = By.id("right-click-me");
    private static final By SHORTCUT_BOX = By.id("shortcut-box");
    private static final By CARD = By.id("draggable");
    private static final By DROP_ZONE = By.id("drop-zone");

    public ActionsPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public boolean hoverRevealsLogout() {
        new Actions(driver).moveToElement(visible(MENU)).perform();
        return visible(LOGOUT).isDisplayed();
    }

    public String doubleClickResult() {
        new Actions(driver).doubleClick(visible(DOUBLE_CLICK)).perform();
        return textOf(By.id("double-click-result"));
    }

    public String rightClickResult() {
        new Actions(driver).contextClick(visible(RIGHT_CLICK)).perform();
        return textOf(By.id("right-click-result"));
    }

    public String shiftAResult() {
        new Actions(driver)
                .click(visible(SHORTCUT_BOX))
                .keyDown(Keys.SHIFT).sendKeys("a").keyUp(Keys.SHIFT)
                .perform();
        return textOf(By.id("shortcut-result"));
    }

    public String dragCardToDropZone() {
        new Actions(driver).dragAndDrop(visible(CARD), visible(DROP_ZONE)).perform();
        return textOf(DROP_ZONE);
    }
}
