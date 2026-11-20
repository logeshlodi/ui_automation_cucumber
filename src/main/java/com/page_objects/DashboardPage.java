package com.page_objects;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class DashboardPage extends BasePage {
    private static final By HEADER = By.cssSelector("h6.oxd-topbar-header-breadcrumb-module");

    public DashboardPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public boolean isDisplayed() {
        return visible(HEADER).getText().equalsIgnoreCase("Dashboard");
    }
}
