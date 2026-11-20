package com.steps;

import com.config.FrameworkConfig;
import com.webdriver.manager.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.junit.jupiter.api.Assumptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class UiHooks {
    @Before("@ui")
    public void startBrowser() {
        FrameworkConfig configuration = FrameworkConfig.load();
        Assumptions.assumeTrue(configuration.hasUiCredentials(),
                "Set ORANGEHRM_USERNAME and ORANGEHRM_PASSWORD before running -Pui.");
        DriverManager.start(configuration);
    }

    @AfterStep("@ui")
    public void attachFailureScreenshot(Scenario scenario) {
        if (scenario.isFailed() && DriverManager.hasDriver()) {
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "failure-screenshot");
        }
    }

    @After("@ui")
    public void stopBrowser() {
        DriverManager.quit();
    }
}
