package com.steps;

import com.config.Browser;
import com.utilities.DropdownStrategy;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class ConfigurationSteps {
    private Browser browser;
    private String requestedStrategy;

    @Given("a supported browser configuration of {string}")
    public void aSupportedBrowserConfigurationOf(String browserName) {
        browser = Browser.from(browserName);
    }

    @Then("the framework resolves the browser as {string}")
    public void theFrameworkResolvesTheBrowserAs(String expectedBrowser) {
        Assertions.assertEquals(Browser.from(expectedBrowser), browser);
    }

    @When("a feature file asks for the drop-down strategy {string}")
    public void aFeatureFileAsksForTheDropDownStrategy(String strategy) {
        requestedStrategy = strategy;
    }

    @Then("the framework uses the {string} strategy")
    public void theFrameworkUsesTheStrategy(String expected) {
        Assertions.assertEquals(DropdownStrategy.valueOf(expected), DropdownStrategy.from(requestedStrategy));
    }

    @Then("the framework rejects it with a message listing text, value and index")
    public void theFrameworkRejectsIt() {
        IllegalArgumentException error = Assertions.assertThrows(IllegalArgumentException.class,
                () -> DropdownStrategy.from(requestedStrategy));
        Assertions.assertTrue(error.getMessage().contains("text, value, index"), error.getMessage());
    }
}
