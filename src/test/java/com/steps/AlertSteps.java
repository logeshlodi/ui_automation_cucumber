package com.steps;

import com.page_objects.practice.AlertsPage;
import com.support.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class AlertSteps {
    private final TestContext context;
    private AlertsPage alerts;

    public AlertSteps(TestContext context) {
        this.context = context;
    }

    @When("the user accepts the alert")
    public void theUserAcceptsTheAlert() {
        alerts = context.page(AlertsPage::new).acceptAlert();
    }

    @When("the user {word} the delete confirmation")
    public void theUserAnswersTheDeleteConfirmation(String answer) {
        alerts = context.page(AlertsPage::new).answerConfirm("accepts".equals(answer));
    }

    @When("the user answers the rename prompt with {string}")
    public void theUserAnswersTheRenamePrompt(String name) {
        alerts = context.page(AlertsPage::new).answerPrompt(name);
    }

    @Then("the dialog said {string}")
    public void theDialogSaid(String expected) {
        Assertions.assertEquals(expected, alerts.lastAlertText());
    }

    @Then("the alert result is {string}")
    public void theAlertResultIs(String expected) {
        Assertions.assertEquals(expected, alerts.result());
    }
}
