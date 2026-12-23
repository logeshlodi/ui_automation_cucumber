package com.page_objects.practice;

import com.page_objects.BasePage;
import com.utilities.DropdownStrategy;
import java.net.URI;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Practice-site version of the OrangeHRM Directory search from the original framework. */
public final class DirectoryPage extends BasePage {
    private static final By JOB_TITLE = By.id("job-title");
    private static final By SEARCH = By.id("search");
    private static final By FIRST_RESULT_NAME = By.cssSelector("#results .employee-card .employee-name");
    private static final By EMPTY_STATE = By.id("no-records");

    public DirectoryPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public DirectoryPage open(URI url) {
        driver.navigate().to(url.toString());
        visible(JOB_TITLE);
        return this;
    }

    public DirectoryPage selectJobTitle(String option, DropdownStrategy strategy) {
        select(JOB_TITLE, strategy, option);
        return this;
    }

    public DirectoryPage search() {
        click(SEARCH);
        return this;
    }

    /** Waits for the asynchronous search to finish, then returns the first person listed. */
    public String firstEmployeeName() {
        return textOf(FIRST_RESULT_NAME);
    }

    public String emptyStateMessage() {
        return textOf(EMPTY_STATE);
    }
}
