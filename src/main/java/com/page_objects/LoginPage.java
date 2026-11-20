package com.page_objects;

import java.net.URI;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class LoginPage extends BasePage {
    private static final By USERNAME = By.cssSelector("input[name='username']");
    private static final By PASSWORD = By.cssSelector("input[name='password']");
    private static final By LOGIN_BUTTON = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public LoginPage open(URI url) {
        driver.navigate().to(url.toString());
        visible(USERNAME);
        return this;
    }

    public void signIn(String username, String password) {
        visible(USERNAME).sendKeys(username);
        visible(PASSWORD).sendKeys(password);
        click(LOGIN_BUTTON);
    }
}
