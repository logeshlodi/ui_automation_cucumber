package com.webdriver.manager;

import com.config.Browser;
import com.config.FrameworkConfig;
import java.net.MalformedURLException;
import java.net.URI;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebDriver;

/** Creates one isolated browser session per executing test thread. */
public final class DriverManager {
    private static final Logger LOGGER = LogManager.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static final String WINDOW_SIZE = "--window-size=1920,1080";
    private static final Path DOWNLOAD_DIRECTORY = Path.of("target", "downloads").toAbsolutePath();

    private DriverManager() {
    }

    public static WebDriver start(FrameworkConfig configuration) {
        if (DRIVER.get() != null) {
            return DRIVER.get();
        }

        // Factory: the same options object drives a local browser or a Selenium Grid node.
        MutableCapabilities options = switch (configuration.browser()) {
            case CHROME -> chromeOptions(configuration.headless());
            case EDGE -> edgeOptions(configuration.headless());
            case FIREFOX -> firefoxOptions(configuration.headless());
        };
        WebDriver driver = configuration.remoteUrl()
                .map(gridUrl -> remoteDriver(gridUrl, options))
                .orElseGet(() -> localDriver(configuration.browser(), options));

        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        // The window size is a start-up argument (see the options below), not a setSize() call:
        // resizing several fresh headless Edge windows at once can hang until the HTTP timeout.
        DRIVER.set(driver);
        LOGGER.info("Started {} browser in {} mode on {}.", configuration.browser(),
                configuration.headless() ? "headless" : "headed",
                configuration.remoteUrl().map(url -> "the Selenium Grid at " + url).orElse("this machine"));
        return driver;
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("No browser session is active for this test thread.");
        }
        return driver;
    }

    private static WebDriver localDriver(com.config.Browser browser, MutableCapabilities options) {
        return switch (browser) {
            case CHROME -> new ChromeDriver((ChromeOptions) options);
            case EDGE -> new EdgeDriver((EdgeOptions) options);
            case FIREFOX -> new FirefoxDriver((FirefoxOptions) options);
        };
    }

    private static WebDriver remoteDriver(URI gridUrl, MutableCapabilities options) {
        try {
            RemoteWebDriver driver = new RemoteWebDriver(gridUrl.toURL(), options);
            // Uploads: send local files to the remote browser instead of passing a path it cannot see.
            driver.setFileDetector(new LocalFileDetector());
            return driver;
        } catch (MalformedURLException exception) {
            throw new IllegalArgumentException("remote.url is not a valid URL: " + gridUrl, exception);
        }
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
        options.addArguments("--disable-dev-shm-usage", "--no-sandbox", WINDOW_SIZE);
        options.setExperimentalOption("prefs", chromiumDownloadPreferences());
        if (headless) {
            options.addArguments("--headless=new");
        }
        return options;
    }

    private static EdgeOptions edgeOptions(boolean headless) {
        EdgeOptions options = new EdgeOptions();
        // Edge is Chromium-based: in containers and CI runners it needs the same flags as Chrome,
        // or it exits at start-up ("session not created: ... instance exited").
        options.addArguments("--disable-dev-shm-usage", "--no-sandbox", WINDOW_SIZE);
        options.setExperimentalOption("prefs", chromiumDownloadPreferences());
        if (headless) {
            options.addArguments("--headless=new");
        }
        return options;
    }

    private static FirefoxOptions firefoxOptions(boolean headless) {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--width=1920", "--height=1080");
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
