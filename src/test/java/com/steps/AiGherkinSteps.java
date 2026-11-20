package com.steps;

import com.ai.AiGherkinGenerator;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class AiGherkinSteps {
    private String draft;

    @When("I ask the AI assistant to draft a scenario from:")
    public void iAskTheAiAssistantToDraftAScenarioFrom(String acceptanceCriteria) {
        draft = AiGherkinGenerator.fromLocalEnvironment().draftScenario(acceptanceCriteria);
    }

    @Then("the draft contains executable Gherkin structure")
    public void theDraftContainsExecutableGherkinStructure() {
        Assertions.assertAll(
                () -> Assertions.assertTrue(draft.startsWith("Feature:"), "A draft must start with Feature:."),
                () -> Assertions.assertTrue(draft.contains("Scenario:"), "A draft must contain Scenario:."),
                () -> Assertions.assertTrue(draft.contains("Given "), "A draft must contain Given."),
                () -> Assertions.assertTrue(draft.contains("When "), "A draft must contain When."),
                () -> Assertions.assertTrue(draft.contains("Then "), "A draft must contain Then."));
    }
}
