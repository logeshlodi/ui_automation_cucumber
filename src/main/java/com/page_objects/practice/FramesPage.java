package com.page_objects.practice;

import com.page_objects.BasePage;
import java.time.Duration;
import java.util.Locale;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Switching into an iframe by id, by name or by element, and back out again. */
public final class FramesPage extends BasePage {
    private static final By EDITOR_FRAME = By.id("editor-frame");
    private final WebDriverWait wait;

    public FramesPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
        this.wait = new WebDriverWait(driver, timeout);
    }

    public FramesPage switchToEditorFrameBy(String how) {
        switch (how.trim().toLowerCase(Locale.ROOT)) {
            case "id" -> wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("editor-frame"));
            case "name" -> wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("editor"));
            case "element" -> wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(EDITOR_FRAME));
            default -> throw new IllegalArgumentException("Switch to a frame by id, name or element, not '" + how + "'.");
        }
        return this;
    }

    public String saveNote(String note) {
        type(By.id("note"), note);
        click(By.id("save-note"));
        return textOf(By.id("saved-note"));
    }

    public String nestedFrameText() {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("nested-frame")));
        String text = textOf(By.id("nested-text"));
        driver.switchTo().parentFrame();
        return text;
    }

    public String mainPageTextAfterLeavingFrames() {
        driver.switchTo().defaultContent();
        return textOf(By.id("outer-text"));
    }
}
