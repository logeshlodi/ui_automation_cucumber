package com.page_objects.practice;

import com.page_objects.BasePage;
import com.utilities.DropdownStrategy;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** Text box, drop-down, radio buttons and a checkbox, filled through a fluent API. */
public final class RegistrationPage extends BasePage {
    public RegistrationPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public RegistrationPage fullName(String name) {
        type(By.id("full-name"), name);
        return this;
    }

    public RegistrationPage track(String track) {
        if (!track.isBlank()) {
            select(By.id("track"), DropdownStrategy.TEXT, track);
        }
        return this;
    }

    public RegistrationPage session(String session) {
        if (!session.isBlank()) {
            click(By.cssSelector("input[name='session'][value='%s']".formatted(session)));
        }
        return this;
    }

    public RegistrationPage newsletter(boolean wanted) {
        WebElement checkbox = visible(By.id("newsletter"));
        if (checkbox.isSelected() != wanted) {
            checkbox.click();
        }
        return this;
    }

    public String register() {
        click(By.id("register"));
        return textOf(By.id("registration-summary"));
    }
}
