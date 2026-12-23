package com.page_objects.practice;

import com.page_objects.BasePage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;

/**
 * File upload is plain {@code sendKeys} of an absolute path into an {@code input type=file}.
 * Downloads need the browser told where to save files (see DriverManager), and a wait for the
 * file to finish arriving on disk.
 */
public final class FilesPage extends BasePage {
    private final Duration timeout;

    public FilesPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
        this.timeout = timeout;
    }

    public String upload(Path file) {
        driver.findElement(By.id("file-input")).sendKeys(file.toAbsolutePath().toString());
        return textOf(By.id("uploaded-file"));
    }

    public Path download(Path downloadDirectory, String expectedFileName) {
        Path expected = downloadDirectory.resolve(expectedFileName);
        click(By.id("download-link"));
        return new FluentWait<>(expected)
                .withTimeout(timeout)
                .pollingEvery(Duration.ofMillis(250))
                .withMessage("Waiting for " + expected + " to download")
                .until(path -> Files.isRegularFile(path) ? path : null);
    }
}
