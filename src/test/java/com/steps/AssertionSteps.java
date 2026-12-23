package com.steps;

import com.page_objects.practice.ProfilePage;
import com.support.TestContext;
import io.cucumber.java.en.Then;
import java.util.Map;
import org.assertj.core.api.SoftAssertions;

/**
 * Hard assertions stop at the first failure. Soft assertions collect every failure in the block
 * and report them together, which suits checking many fields of one screen.
 */
public class AssertionSteps {
    private final TestContext context;

    public AssertionSteps(TestContext context) {
        this.context = context;
    }

    @Then("the profile card shows:")
    public void theProfileCardShows(Map<String, String> expected) {
        ProfilePage profile = context.page(ProfilePage::new);
        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(profile.name()).as("name").isEqualTo(expected.get("name"));
            softly.assertThat(profile.role()).as("role").isEqualTo(expected.get("role"));
            softly.assertThat(profile.email()).as("email").isEqualTo(expected.get("email"));
            softly.assertThat(profile.location()).as("location").isEqualTo(expected.get("location"));
        });
    }
}
