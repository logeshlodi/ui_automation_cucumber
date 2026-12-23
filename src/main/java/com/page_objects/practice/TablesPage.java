package com.page_objects.practice;

import com.page_objects.BasePage;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** Reads an HTML table into a list of rows keyed by column header. */
public final class TablesPage extends BasePage {
    private static final By TABLE = By.id("employees");

    public TablesPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
    }

    public List<Map<String, String>> rows() {
        WebElement table = visible(TABLE);
        List<String> headers = table.findElements(By.cssSelector("thead th")).stream()
                .map(header -> header.getText().strip())
                .toList();
        return table.findElements(By.cssSelector("tbody tr")).stream()
                .map(row -> {
                    List<WebElement> cells = row.findElements(By.tagName("td"));
                    Map<String, String> values = new LinkedHashMap<>();
                    for (int i = 0; i < headers.size(); i++) {
                        values.put(headers.get(i), cells.get(i).getText().strip());
                    }
                    return values;
                })
                .toList();
    }

    public String cell(String rowName, String column) {
        return rows().stream()
                .filter(row -> rowName.equals(row.get("Name")))
                .map(row -> row.get(column))
                .findFirst()
                .orElseThrow(() -> new AssertionError("No row named " + rowName));
    }
}
