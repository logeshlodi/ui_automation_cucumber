package com.page_objects.practice;

import com.page_objects.BasePage;
import java.net.URI;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Practice-site version of the OrangeHRM "Employee Timesheets" lookup from the original framework. */
public final class TimesheetPage extends BasePage {
    private static final By EMPLOYEE_NAME = By.cssSelector("input[placeholder='Type for hints...']");
    private static final By VIEW = By.xpath("//button[@type='submit'][normalize-space()='View']");
    private static final By WARNING = By.cssSelector(".message.warning");
    private static final By PENDING_PERIOD = By.cssSelector("#pending-timesheets tbody tr td.period");

    public TimesheetPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public TimesheetPage open(URI url) {
        driver.navigate().to(url.toString());
        visible(EMPLOYEE_NAME);
        return this;
    }

    public TimesheetPage enterEmployeeName(String name) {
        type(EMPLOYEE_NAME, name);
        return this;
    }

    public TimesheetPage view() {
        click(VIEW);
        return this;
    }

    public String warningMessage() {
        return textOf(WARNING);
    }

    public String firstPendingPeriod() {
        return textOf(PENDING_PERIOD);
    }
}
