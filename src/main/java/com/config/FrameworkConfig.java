package com.config;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.time.Duration;
import java.util.Properties;

public record FrameworkConfig(
        URI appUrl,
        Browser browser,
        boolean headless,
        Duration timeout,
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
                LocalEnvironment.resolve("orangehrm.username", "ORANGEHRM_USERNAME", ""),
                LocalEnvironment.resolve("orangehrm.password", "ORANGEHRM_PASSWORD", ""),
                resolve(properties, "openai.model", "OPENAI_MODEL"));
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
