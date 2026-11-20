package com.config;

import java.util.Locale;

public enum Browser {
    CHROME,
    EDGE,
    FIREFOX;

    public static Browser from(String value) {
        try {
            return Browser.valueOf(value.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException(
                    "Unsupported browser '%s'. Supported values: chrome, edge, firefox.".formatted(value),
                    exception);
        }
    }
}
