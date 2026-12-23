package com.steps;

import com.page_objects.practice.RegistrationPage;
import com.support.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.Map;
import org.junit.jupiter.api.Assertions;

/** Data-driven form filling: a Gherkin data table becomes a Map, a Scenario Outline row becomes arguments. */
public class RegistrationSteps {
    private final TestContext context;
    private String summary;

    public RegistrationSteps(TestContext context) {
        this.context = context;
    }

    @When("the user registers with:")
    public void theUserRegistersWith(Map<String, String> details) {
        summary = register(details.get("name"), details.get("track"), details.get("session"),
                "yes".equalsIgnoreCase(details.get("newsletter")));
    }

    @When("the user registers as {string} for {string} in the {string} session")
    public void theUserRegistersAs(String name, String track, String session) {
        summary = register(name, track, session, false);
    }

    @Then("the registration summary is {string}")
    public void theRegistrationSummaryIs(String expected) {
        Assertions.assertEquals(expected, summary);
    }

    private String register(String name, String track, String session, boolean newsletter) {
        return context.page(RegistrationPage::new)
                .fullName(name)
                .track(track)
                .session(session)
                .newsletter(newsletter)
                .register();
    }
}
