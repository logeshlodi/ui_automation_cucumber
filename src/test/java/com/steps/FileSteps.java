package com.steps;

import com.page_objects.practice.FilesPage;
import com.support.TestContext;
import com.webdriver.manager.DriverManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Assertions;

public class FileSteps {
    private final TestContext context;
    private String uploadMessage;
    private Path downloaded;

    public FileSteps(TestContext context) {
        this.context = context;
    }

    @When("the user uploads the test data file {string}")
    public void theUserUploadsTheTestDataFile(String fileName) throws URISyntaxException {
        Path file = Path.of(getClass().getResource("/test-data/" + fileName).toURI());
        uploadMessage = context.page(FilesPage::new).upload(file);
    }

    @Then("the page confirms {string}")
    public void thePageConfirms(String expected) {
        Assertions.assertEquals(expected, uploadMessage);
    }

    @When("the user downloads {string}")
    public void theUserDownloads(String fileName) throws IOException {
        Files.createDirectories(DriverManager.downloadDirectory());
        Files.deleteIfExists(DriverManager.downloadDirectory().resolve(fileName));
        downloaded = context.page(FilesPage::new).download(DriverManager.downloadDirectory(), fileName);
    }

    @Then("the downloaded file contains {string}")
    public void theDownloadedFileContains(String expected) throws IOException {
        Assertions.assertTrue(Files.readString(downloaded).contains(expected),
                "Downloaded file " + downloaded + " should contain " + expected);
    }
}
