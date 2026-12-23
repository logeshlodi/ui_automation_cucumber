package com.steps;

import com.support.TestContext;
import io.cucumber.java.en.Given;

/** Navigation shared by every @lab lesson. */
public class PracticeSiteSteps {
    private final TestContext context;

    public PracticeSiteSteps(TestContext context) {
        this.context = context;
    }

    @Given("the practice page {string} is open")
    public void thePracticePageIsOpen(String page) {
        context.openPracticePage(page);
    }
}
