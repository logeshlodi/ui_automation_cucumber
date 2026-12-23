package com.utilities;

import java.util.Locale;
import org.openqa.selenium.support.ui.Select;

/**
 * Strategy pattern for Selenium's {@link Select}: each constant knows one way to pick an option.
 *
 * <p>This replaces the original {@code CommonUtils.selectFromDropDown(element, "text", value)}
 * helper. The old switch logged an error and carried on when the strategy name was wrong, so a
 * typo in a feature file silently selected nothing. An enum fails fast with a clear message.
 */
public enum DropdownStrategy {
    /** Matches the option text the user sees, for example "Chief Executive Officer". */
    TEXT {
        @Override
        public void select(Select dropdown, String option) {
            dropdown.selectByVisibleText(option);
        }
    },
    /** Matches the option's {@code value} attribute, for example "ceo". */
    VALUE {
        @Override
        public void select(Select dropdown, String option) {
            dropdown.selectByValue(option);
        }
    },
    /** Matches the zero-based position in the list. The most brittle choice, shown for completeness. */
    INDEX {
        @Override
        public void select(Select dropdown, String option) {
            dropdown.selectByIndex(Integer.parseInt(option.trim()));
        }
    };

    public abstract void select(Select dropdown, String option);

    public static DropdownStrategy from(String name) {
        try {
            return valueOf(name.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException | NullPointerException exception) {
            throw new IllegalArgumentException(
                    "Unsupported drop-down strategy '%s'. Supported values: text, value, index.".formatted(name),
                    exception);
        }
    }
}
