package com.support;

import com.config.FrameworkConfig;
import com.webdriver.manager.DriverManager;
import java.net.URI;
import java.time.Duration;
import org.openqa.selenium.WebDriver;

/**
 * Per-scenario shared state, injected by cucumber-picocontainer into every step class and hook
 * that asks for it in its constructor.
 *
 * <p>Before this, each step method called {@code FrameworkConfig.load()} again and kept its own
 * copy in a field. Dependency injection gives every class in one scenario the same objects, and
 * a fresh set for the next scenario, which keeps scenarios isolated.
 */
public class TestContext {
    private final FrameworkConfig configuration = FrameworkConfig.load();
    private URI practiceSite;

    public FrameworkConfig config() {
        return configuration;
    }

    /** Constructor shape shared by every practice page object, so {@link #page} can build any of them. */
    @FunctionalInterface
    public interface PageConstructor<T> {
        T create(WebDriver driver, Duration timeout, boolean highlight);
    }

    /** Small factory: {@code context.page(TablesPage::new)} wires the driver and settings in once. */
    public <T> T page(PageConstructor<T> constructor) {
        return constructor.create(driver(), configuration.timeout(), configuration.highlightElements());
    }

    public WebDriver driver() {
        return DriverManager.getDriver();
    }

    void usePracticeSite(URI baseUrl) {
        this.practiceSite = baseUrl;
    }

    /** Opens a page of the bundled practice site in the current browser. */
    public void openPracticePage(String path) {
        driver().navigate().to(practicePage(path).toString());
    }

    /** Resolves a page of the bundled practice site, for example {@code practicePage("directory.html")}. */
    public URI practicePage(String path) {
        if (practiceSite == null) {
            throw new IllegalStateException("The practice site only runs for scenarios tagged @lab.");
        }
        return practiceSite.resolve(path);
    }
}
