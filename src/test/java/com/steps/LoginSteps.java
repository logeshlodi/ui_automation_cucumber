package com.steps;

import com.config.FrameworkConfig;
import com.page_objects.DashboardPage;
import com.page_objects.LoginPage;
import com.webdriver.manager.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class LoginSteps {
    private FrameworkConfig configuration;

    @Given("the OrangeHRM login page is open")
    public void theOrangeHrmLoginPageIsOpen() {
        configuration = FrameworkConfig.load();
        new LoginPage(DriverManager.getDriver(), configuration.timeout()).open(configuration.appUrl());
    }

    @When("the user signs in with the configured credentials")
    public void theUserSignsInWithTheConfiguredCredentials() {
        new LoginPage(DriverManager.getDriver(), configuration.timeout())
                .signIn(configuration.username(), configuration.password());
    }

    @Then("the OrangeHRM dashboard is displayed")
    public void theOrangeHrmDashboardIsDisplayed() {
        Assertions.assertTrue(new DashboardPage(DriverManager.getDriver(), configuration.timeout()).isDisplayed(),
                "The dashboard should be visible after sign-in.");
    }
}
