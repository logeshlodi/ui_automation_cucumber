package com.steps;

import com.page_objects.DashboardPage;
import com.page_objects.LoginPage;
import com.support.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class LoginSteps {
    private final TestContext context;

    public LoginSteps(TestContext context) {
        this.context = context;
    }

    @Given("the OrangeHRM login page is open")
    public void theOrangeHrmLoginPageIsOpen() {
        loginPage().open(context.config().appUrl());
    }

    @When("the user signs in with the configured credentials")
    public void theUserSignsInWithTheConfiguredCredentials() {
        loginPage().signIn(context.config().username(), context.config().password());
    }

    @Then("the OrangeHRM dashboard is displayed")
    public void theOrangeHrmDashboardIsDisplayed() {
        Assertions.assertTrue(new DashboardPage(context.driver(), context.config().timeout()).isDisplayed(),
                "The dashboard should be visible after sign-in.");
    }

    private LoginPage loginPage() {
        return new LoginPage(context.driver(), context.config().timeout());
    }
}
