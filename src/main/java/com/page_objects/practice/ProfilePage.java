package com.page_objects.practice;

import com.page_objects.BasePage;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class ProfilePage extends BasePage {
    public ProfilePage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public String name() {
        return textOf(By.cssSelector("#profile-card .profile-name"));
    }

    public String role() {
        return textOf(By.cssSelector("#profile-card .profile-role"));
    }

    public String email() {
        return textOf(By.cssSelector("#profile-card .profile-email"));
    }

    public String location() {
        return textOf(By.cssSelector("#profile-card .profile-location"));
    }
}
