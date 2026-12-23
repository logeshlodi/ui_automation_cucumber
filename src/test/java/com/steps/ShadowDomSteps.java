package com.steps;

import com.page_objects.practice.ShadowDomPage;
import com.support.TestContext;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;

public class ShadowDomSteps {
    private final TestContext context;

    public ShadowDomSteps(TestContext context) {
        this.context = context;
    }

    @Then("the badge inside the shadow root shows {string}")
    public void theBadgeInsideTheShadowRootShows(String expected) {
        Assertions.assertEquals(expected, context.page(ShadowDomPage::new).userName());
    }

    @Then("following the user inside the shadow root shows {string}")
    public void followingTheUserShows(String expected) {
        Assertions.assertEquals(expected, context.page(ShadowDomPage::new).followAndReadStatus());
    }
}
