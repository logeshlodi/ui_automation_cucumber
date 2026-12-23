package com.steps;

import com.page_objects.practice.LocatorsPage;
import com.support.TestContext;
import com.utilities.LocatorType;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;

public class LocatorSteps {
    private final TestContext context;
    private WebElement located;

    public LocatorSteps(TestContext context) {
        this.context = context;
    }

    @When("the user locates an element by {string} using {string}")
    public void theUserLocatesAnElementBy(String type, String value) {
        located = context.page(LocatorsPage::new).find(LocatorType.from(type).by(value));
    }

    @When("the user locates the input below the Email field with a relative locator")
    public void theUserLocatesTheInputBelowTheEmailField() {
        located = context.page(LocatorsPage::new).inputBelowEmail();
    }

    @Then("the located element has the {string} attribute {string}")
    public void theLocatedElementHasTheAttribute(String attribute, String expected) {
        String actual = located.getDomAttribute(attribute);
        Assertions.assertNotNull(actual, "The element has no " + attribute + " attribute.");
        Assertions.assertTrue(actual.endsWith(expected), "Expected " + attribute + " ending in " + expected + " but was " + actual);
    }
}
