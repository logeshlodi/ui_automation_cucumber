package com.support;

import com.webdriver.manager.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.junit.jupiter.api.Assumptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Browser lifecycle hooks. Tag expressions decide which scenarios get a browser:
 * {@code @lab} uses the bundled practice site, {@code @ui} uses the live OrangeHRM demo.
 * Scenarios tagged {@code @framework} never open a browser.
 */
public class BrowserHooks {
    private final TestContext context;

    public BrowserHooks(TestContext context) {
        this.context = context;
    }

    @Before("@lab")
    public void startLabBrowser() {
        context.usePracticeSite(PracticeSite.start(context.config().practiceSiteHost()));
        DriverManager.start(context.config());
    }

    @Before("@ui")
    public void startLiveBrowser() {
        Assumptions.assumeTrue(context.config().hasUiCredentials(),
                "Set ORANGEHRM_USERNAME and ORANGEHRM_PASSWORD before running -Pui.");
        DriverManager.start(context.config());
    }

    @AfterStep("@lab or @ui")
    public void attachFailureScreenshot(Scenario scenario) {
        if (scenario.isFailed() && DriverManager.hasDriver()) {
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "failure-screenshot");
        }
    }

    @After("@lab or @ui")
    public void stopBrowser() {
        DriverManager.quit();
    }

    @AfterAll
    public static void stopPracticeSite() {
        PracticeSite.stop();
    }
}
