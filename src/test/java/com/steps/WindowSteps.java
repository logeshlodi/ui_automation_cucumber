package com.steps;

import com.page_objects.practice.WindowsPage;
import com.support.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class WindowSteps {
    private final TestContext context;
    private WindowsPage windows;
    private String helpTitle;

    public WindowSteps(TestContext context) {
        this.context = context;
    }

    @When("the user opens help in a new tab")
    public void theUserOpensHelpInANewTab() {
        windows = context.page(WindowsPage::new);
        helpTitle = windows.openHelpAndReadTitle();
    }

    @Then("the new tab shows {string}")
    public void theNewTabShows(String expected) {
        Assertions.assertEquals(expected, helpTitle);
    }

    @Then("closing it returns to the page titled {string}")
    public void closingItReturnsToThePageTitled(String expected) {
        Assertions.assertEquals(expected, windows.closeHelpAndReturn());
    }

    @Then("opening a blank tab gives {int} open windows")
    public void openingABlankTabGivesOpenWindows(int expected) {
        Assertions.assertEquals(expected, context.page(WindowsPage::new).openBlankTabAndCountWindows());
    }
}
