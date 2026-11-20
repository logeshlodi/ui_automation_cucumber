package com.steps;

import com.config.Browser;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;

public class ConfigurationSteps {
    private Browser browser;

    @Given("a supported browser configuration of {string}")
    public void aSupportedBrowserConfigurationOf(String browserName) {
        browser = Browser.from(browserName);
    }

    @Then("the framework resolves the browser as {string}")
    public void theFrameworkResolvesTheBrowserAs(String expectedBrowser) {
        Assertions.assertEquals(Browser.from(expectedBrowser), browser);
    }
}
