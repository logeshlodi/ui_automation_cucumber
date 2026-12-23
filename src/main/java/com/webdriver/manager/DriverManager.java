package com.webdriver.manager;

import com.config.Browser;
import com.config.FrameworkConfig;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/** Creates one isolated browser session per executing test thread. */
public final class DriverManager {
    private static final Logger LOGGER = LogManager.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static final Path DOWNLOAD_DIRECTORY = Path.of("target", "downloads").toAbsolutePath();

    private DriverManager() {
    }

    public static WebDriver start(FrameworkConfig configuration) {
        if (DRIVER.get() != null) {
            return DRIVER.get();
        }

        WebDriver driver = switch (configuration.browser()) {
            case CHROME -> new ChromeDriver(chromeOptions(configuration.headless()));
            case EDGE -> new EdgeDriver(edgeOptions(configuration.headless()));
            case FIREFOX -> new FirefoxDriver(firefoxOptions(configuration.headless()));
        };

        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().window().setSize(new Dimension(1920, 1080));
        DRIVER.set(driver);
        LOGGER.info("Started {} browser in {} mode.", configuration.browser(),
                configuration.headless() ? "headless" : "headed");
        return driver;
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("No browser session is active for this test thread.");
        }
        return driver;
    }

    /** Where every browser saves downloaded files, so download lessons can find them. */
    public static Path downloadDirectory() {
        return DOWNLOAD_DIRECTORY;
    }

    public static boolean hasDriver() {
        return DRIVER.get() != null;
    }

    public static void quit() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            return;
        }

        try {
            driver.quit();
        } finally {
            DRIVER.remove();
        }
    }

    private static ChromeOptions chromeOptions(boolean headless) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-dev-shm-usage", "--no-sandbox");
        options.setExperimentalOption("prefs", chromiumDownloadPreferences());
        if (headless) {
            options.addArguments("--headless=new");
        }
        return options;
    }

    private static EdgeOptions edgeOptions(boolean headless) {
        EdgeOptions options = new EdgeOptions();
        options.setExperimentalOption("prefs", chromiumDownloadPreferences());
        if (headless) {
            options.addArguments("--headless=new");
        }
        return options;
    }

    private static FirefoxOptions firefoxOptions(boolean headless) {
        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("browser.download.folderList", 2);
        options.addPreference("browser.download.dir", DOWNLOAD_DIRECTORY.toString());
        options.addPreference("browser.download.useDownloadDir", true);
        options.addPreference("browser.helperApps.neverAsk.saveToDisk", "text/plain,application/octet-stream");
        if (headless) {
            options.addArguments("-headless");
        }
        return options;
    }

    private static Map<String, Object> chromiumDownloadPreferences() {
        return Map.of(
                "download.default_directory", DOWNLOAD_DIRECTORY.toString(),
                "download.prompt_for_download", false);
    }
}
