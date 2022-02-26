package com.page_objects;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utilities.CommonUtils;
import com.webdriver.manager.DriverManager;

public class LoginPage {

	WebDriver driver = DriverManager.getDriver();

	private static final Logger LOGGER = LogManager.getLogger(LoginPage.class);

	private static LoginPage LoginInstance;

	private LoginPage() {

	}

	public static LoginPage getInstance() {

		if (LoginInstance == null) {
			LoginInstance = new LoginPage();
		}
		return LoginInstance;

	}

	// Using Page Factory
	/*
	 * @FindBy(id="txtUsername") private WebElement USERNAME;
	 * 
	 * @FindBy(id="txtPassword") private WebElement PASSWORD;
	 * 
	 * @FindBy(id="btnLogin") private WebElement LOGIN_BUTTON;
	 */

	// Using By Locators
	By USERNAME = By.id("txtUsername");
	By PASSWORD = By.id("txtPassword");
	By LOGIN_BUTTON = By.id("btnLogin");

	// Using Getter Methods
	/*
	 * public WebElement getUSERNAME() { return USERNAME; }
	 * 
	 * public WebElement getPASSWORD() { return PASSWORD; }
	 * 
	 * public WebElement getLOGIN_BUTTON() { return LOGIN_BUTTON; }
	 */

	public void enterUserName(String userName) {

		try {

			// For Page Factory
			//CommonUtils.getInstance().highlightElement(USERNAME);
			//USERNAME.sendKeys(userName);

			// For By Locators
			CommonUtils.getInstance().highlightElement(driver.findElement(USERNAME));
			driver.findElement(USERNAME).sendKeys(userName);

		} catch (Exception e) {
			LOGGER.info("Element not found. Trying to find it for one more time using explicit wait");

			try {
				//Using Explicit Wait
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
				wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME));

			} catch (Exception e2) {
				LOGGER.info("Element not found. Please check the locator used");
			}
		}
	}

	public void enterPassword(String password) {

		try {

			//CommonUtils.getInstance().highlightElement(PASSWORD);
			//PASSWORD.sendKeys(password);

			CommonUtils.getInstance().highlightElement(driver.findElement(PASSWORD));
			driver.findElement(PASSWORD).sendKeys(password);

		} catch (Exception e) {
			LOGGER.info("Element not found. Trying to find it for one more time using explicit wait");

			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
				wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD));

			} catch (Exception e2) {
				LOGGER.info("Element not found. Please check the locator used");
			}
		}
	}

	public void clickLoginButton() {

		try {

			//CommonUtils.getInstance().highlightElement(LOGIN_BUTTON);
			//LOGIN_BUTTON.click();

			CommonUtils.getInstance().highlightElement(driver.findElement(LOGIN_BUTTON));
			driver.findElement(LOGIN_BUTTON).click();

		} catch (Exception e) {
			LOGGER.info("Element not found. Trying to find it for one more time using explicit wait");

			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
				wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_BUTTON));

			} catch (Exception e2) {
				LOGGER.info("Element not found. Please check the locator used");
			}
		}
	}

}
