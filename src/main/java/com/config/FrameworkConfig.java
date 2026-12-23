package com.config;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.time.Duration;
import java.util.Optional;
import java.util.Properties;

/**
 * Immutable run configuration. Values come from config.properties and can be overridden by a
 * system property (-Dbrowser=firefox) or an environment variable (BROWSER=firefox). Secrets are
 * never stored in config.properties; they come only from the environment or an ignored .env.local.
 */
public record FrameworkConfig(
        URI appUrl,
        Browser browser,
        boolean headless,
        Duration timeout,
        boolean highlightElements,
        Optional<URI> remoteUrl,
        String practiceSiteHost,
        String username,
        String password,
        String openAiModel) {

    public static FrameworkConfig load() {
        Properties properties = loadProperties();
        return new FrameworkConfig(
                URI.create(resolve(properties, "app.url", "APP_URL")),
                Browser.from(resolve(properties, "browser", "BROWSER")),
                Boolean.parseBoolean(resolve(properties, "headless", "HEADLESS")),
                Duration.ofSeconds(Long.parseLong(resolve(properties, "timeout.seconds", "TIMEOUT_SECONDS"))),
                Boolean.parseBoolean(resolve(properties, "highlight.elements", "HIGHLIGHT_ELEMENTS")),
                Optional.of(LocalEnvironment.resolve("remote.url", "REMOTE_URL", ""))
                        .filter(url -> !url.isBlank())
                        .map(URI::create),
                resolve(properties, "practice.site.host", "PRACTICE_SITE_HOST"),
                LocalEnvironment.resolve("orangehrm.username", "ORANGEHRM_USERNAME", ""),
                LocalEnvironment.resolve("orangehrm.password", "ORANGEHRM_PASSWORD", ""),
                resolve(properties, "openai.model", "OPENAI_MODEL"));
    }

    /** True when browsers should be created on a Selenium Grid instead of this machine. */
    public boolean isRemote() {
        return remoteUrl.isPresent();
    }

    public boolean hasUiCredentials() {
        return !username.isBlank() && !password.isBlank();
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream input = FrameworkConfig.class.getResourceAsStream("/config.properties")) {
            if (input == null) {
                throw new IllegalStateException("Missing config.properties on the classpath.");
            }
            properties.load(input);
            return properties;
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load framework configuration.", exception);
        }
    }

    private static String resolve(Properties properties, String propertyName, String environmentName) {
        String fallback = properties.getProperty(propertyName);
        if (fallback == null || fallback.isBlank()) {
            throw new IllegalStateException("Missing required property: " + propertyName);
        }
        return LocalEnvironment.resolve(propertyName, environmentName, fallback);
    }
}
