package com.steps;

import com.page_objects.practice.FramesPage;
import com.support.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class FrameSteps {
    private final TestContext context;
    private FramesPage frames;
    private String savedNote;

    public FrameSteps(TestContext context) {
        this.context = context;
    }

    @When("the user switches into the editor frame by {string} and saves the note {string}")
    public void theUserSwitchesIntoTheEditorFrame(String how, String note) {
        frames = context.page(FramesPage::new).switchToEditorFrameBy(how);
        savedNote = frames.saveNote(note);
    }

    @Then("the frame shows {string}")
    public void theFrameShows(String expected) {
        Assertions.assertEquals(expected, savedNote);
    }

    @Then("the nested frame says {string}")
    public void theNestedFrameSays(String expected) {
        Assertions.assertEquals(expected, frames.nestedFrameText());
    }

    @Then("after leaving the frames the main page says {string}")
    public void afterLeavingTheFramesTheMainPageSays(String expected) {
        Assertions.assertEquals(expected, frames.mainPageTextAfterLeavingFrames());
    }
}
