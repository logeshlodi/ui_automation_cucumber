package com.steps;

import com.page_objects.practice.TimesheetPage;
import com.support.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

/** The original "Verify pending timesheet" steps, now with real assertions. */
public class TimesheetSteps {
    private final TestContext context;
    private TimesheetPage timesheets;

    public TimesheetSteps(TestContext context) {
        this.context = context;
    }

    @Given("the practice Timesheet page is open")
    public void thePracticeTimesheetPageIsOpen() {
        timesheets = new TimesheetPage(context.driver(), context.config().timeout(),
                context.config().highlightElements())
                .open(context.practicePage("timesheet.html"));
    }

    @When("the user enters the name as {string}")
    public void theUserEntersTheNameAs(String name) {
        timesheets.enterEmployeeName(name);
    }

    @When("clicks on the View button")
    public void clicksOnTheViewButton() {
        timesheets.view();
    }

    @Then("the user should see the message as {string}")
    public void theUserShouldSeeTheMessageAs(String expectedMessage) {
        Assertions.assertEquals(expectedMessage, timesheets.warningMessage());
    }

    @Then("the pending timesheet period is {string}")
    public void thePendingTimesheetPeriodIs(String expectedPeriod) {
        Assertions.assertEquals(expectedPeriod, timesheets.firstPendingPeriod());
    }
}
