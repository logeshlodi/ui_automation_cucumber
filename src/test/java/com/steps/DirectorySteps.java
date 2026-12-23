package com.steps;

import com.page_objects.practice.DirectoryPage;
import com.support.TestContext;
import com.utilities.DropdownStrategy;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

/**
 * The original "Verify CEO name" steps, kept word for word where possible. The old version only
 * logged when the name matched and never failed when it did not; these steps assert.
 */
public class DirectorySteps {
    private final TestContext context;
    private DirectoryPage directory;

    public DirectorySteps(TestContext context) {
        this.context = context;
    }

    @Given("the practice Directory page is open")
    public void thePracticeDirectoryPageIsOpen() {
        directory = new DirectoryPage(context.driver(), context.config().timeout(),
                context.config().highlightElements())
                .open(context.practicePage("directory.html"));
    }

    @When("the user selects the job title as {string} from the drop down using {string}")
    public void theUserSelectsTheJobTitle(String option, String strategy) {
        directory.selectJobTitle(option, DropdownStrategy.from(strategy));
    }

    @When("click the Search button")
    public void clickTheSearchButton() {
        directory.search();
    }

    @Then("the user should see the CEO name as {string}")
    public void theUserShouldSeeTheCeoNameAs(String expectedName) {
        Assertions.assertEquals(expectedName, directory.firstEmployeeName());
    }

    @Then("the directory shows the message {string}")
    public void theDirectoryShowsTheMessage(String expectedMessage) {
        Assertions.assertEquals(expectedMessage, directory.emptyStateMessage());
    }
}
