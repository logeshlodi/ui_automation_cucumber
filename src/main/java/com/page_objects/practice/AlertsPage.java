package com.page_objects.practice;

import com.page_objects.BasePage;
import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Native JavaScript alert, confirm and prompt dialogs. */
public final class AlertsPage extends BasePage {
    private final WebDriverWait wait;
    private String lastAlertText;

    public AlertsPage(WebDriver driver, Duration timeout, boolean highlight) {
        super(driver, timeout, highlight);
        this.wait = new WebDriverWait(driver, timeout);
    }

    public AlertsPage acceptAlert() {
        click(By.id("alert-button"));
        handle(Alert::accept);
        return this;
    }

    public AlertsPage answerConfirm(boolean accept) {
        click(By.id("confirm-button"));
        handle(accept ? Alert::accept : Alert::dismiss);
        return this;
    }

    public AlertsPage answerPrompt(String answer) {
        click(By.id("prompt-button"));
        handle(alert -> {
            alert.sendKeys(answer);
            alert.accept();
        });
        return this;
    }

    public String lastAlertText() {
        return lastAlertText;
    }

    public String result() {
        return textOf(By.id("alert-result"));
    }

    private void handle(java.util.function.Consumer<Alert> action) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        lastAlertText = alert.getText();
        action.accept(alert);
    }
}
