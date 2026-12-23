package com.utilities;

import java.util.Locale;
import org.openqa.selenium.By;

/**
 * The eight classic Selenium locator strategies, named the way a feature file would say them.
 *
 * <p>Preference order in real projects: a dedicated test attribute (data-testid) through CSS,
 * then id, then name, then other CSS, and XPath only when you must walk relative to text or
 * structure. Link text, class name and tag name are shown for completeness.
 */
public enum LocatorType {
    ID {
        @Override
        public By by(String value) {
            return By.id(value);
        }
    },
    NAME {
        @Override
        public By by(String value) {
            return By.name(value);
        }
    },
    CSS {
        @Override
        public By by(String value) {
            return By.cssSelector(value);
        }
    },
    XPATH {
        @Override
        public By by(String value) {
            return By.xpath(value);
        }
    },
    CLASS_NAME {
        @Override
        public By by(String value) {
            return By.className(value);
        }
    },
    TAG_NAME {
        @Override
        public By by(String value) {
            return By.tagName(value);
        }
    },
    LINK_TEXT {
        @Override
        public By by(String value) {
            return By.linkText(value);
        }
    },
    PARTIAL_LINK_TEXT {
        @Override
        public By by(String value) {
            return By.partialLinkText(value);
        }
    };

    public abstract By by(String value);

    /** Accepts "css", "link text", "partial-link-text" and similar spellings. */
    public static LocatorType from(String name) {
        try {
            return valueOf(name.trim().toUpperCase(Locale.ROOT).replace(' ', '_').replace('-', '_'));
        } catch (IllegalArgumentException | NullPointerException exception) {
            throw new IllegalArgumentException("Unsupported locator type '%s'.".formatted(name), exception);
        }
    }
}
