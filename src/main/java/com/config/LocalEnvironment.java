package com.config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Resolves local configuration without logging secret values. System properties take
 * precedence over environment variables, which take precedence over .env.local.
 */
public final class LocalEnvironment {
    private static final Path LOCAL_ENV_FILE = Path.of(".env.local");

    private LocalEnvironment() {
    }

    public static String resolve(String systemProperty, String environmentVariable, String fallback) {
        return nonBlank(System.getProperty(systemProperty))
                .or(() -> nonBlank(System.getenv(environmentVariable)))
                .or(() -> nonBlank(localValues().get(environmentVariable)))
                .orElse(fallback);
    }

    private static Optional<String> nonBlank(String value) {
        return value == null || value.isBlank() ? Optional.empty() : Optional.of(value.trim());
    }

    private static Map<String, String> localValues() {
        if (!Files.isRegularFile(LOCAL_ENV_FILE)) {
            return Map.of();
        }

        Map<String, String> values = new HashMap<>();
        try (var lines = Files.lines(LOCAL_ENV_FILE)) {
            lines.map(String::trim)
                    .filter(line -> !line.isBlank() && !line.startsWith("#"))
                    .forEach(line -> addValue(values, line));
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to read local environment configuration.", exception);
        }
        return values;
    }

    private static void addValue(Map<String, String> values, String line) {
        int separator = line.indexOf('=');
        if (separator <= 0) {
            return;
        }

        String key = line.substring(0, separator).trim();
        String value = line.substring(separator + 1).trim();
        if ((value.startsWith("\"") && value.endsWith("\""))
                || (value.startsWith("'") && value.endsWith("'"))) {
            value = value.substring(1, value.length() - 1);
        }
        values.put(key, value);
    }
}
