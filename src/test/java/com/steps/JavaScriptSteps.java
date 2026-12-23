package com.steps;

import com.page_objects.practice.JavaScriptPage;
import com.support.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class JavaScriptSteps {
    private final TestContext context;

    public JavaScriptSteps(TestContext context) {
        this.context = context;
    }

    @When("the user scrolls the offer into view and claims it")
    public void theUserScrollsTheOfferIntoViewAndClaimsIt() {
        context.page(JavaScriptPage::new).scrollToOfferAndClaimIt();
    }

    @Then("the offer status is {string}")
    public void theOfferStatusIs(String expected) {
        Assertions.assertEquals(expected, context.page(JavaScriptPage::new).offerStatus());
    }

    @Then("JavaScript reads the read-only code as {string}")
    public void javascriptReadsTheReadOnlyCodeAs(String expected) {
        Assertions.assertEquals(expected, context.page(JavaScriptPage::new).valueReadByJavaScript());
    }

    @Then("JavaScript reads the page title as {string}")
    public void javascriptReadsThePageTitleAs(String expected) {
        Assertions.assertEquals(expected, context.page(JavaScriptPage::new).pageTitleReadByJavaScript());
    }
}
