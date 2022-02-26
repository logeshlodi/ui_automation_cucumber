package com.step_definitions;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.opera.OperaDriver;

import com.constants.Constants;
import com.page_objects.LoginPage;
import com.utilities.CommonUtils;
import com.webdriver.manager.DriverManager;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Common_StepDef {

	//public static WebDriver driver;

	private static String scenarioName = null;

	public static String getScenarioName() {

		return scenarioName;
	}

	private static final Logger LOGGER = LogManager.getLogger(Common_StepDef.class);

	@Before
	public void beforeScenario(Scenario scenario) {

		LOGGER.info("Execution Started");

		try {

			scenarioName = scenario.getName();
			LOGGER.info("Instantiation the CommonUtils");
			//CommonUtils commonUtils = new CommonUtils();
			
			LOGGER.info("Loading the properties file");
			CommonUtils.getInstance().loadProperties();

			//commonUtils.loadProperties();
			//CommonUtils.loadProperties();

			LOGGER.info("Checking the Driver is null or not?");
			//if(driver==null)
			if(DriverManager.getDriver()==null) {
				LOGGER.info("Driver is NULL, Instantiating it");
				DriverManager.launchBrowser();
				CommonUtils.getInstance().initWebElements();
				//commonUtils.initWebElements();

				login();
			}

		} catch (Exception e) {
			LOGGER.error(e);
			CommonUtils.getInstance().takeScreenshot();
			Assert.fail(e.getMessage());
		}

	}

	private void login() {

		DriverManager.getDriver().get(Constants.APP_URL);

		LoginPage.getInstance().enterUserName(Constants.USERNAME);
		LoginPage.getInstance().enterPassword(Constants.PASSWORD);
		LoginPage.getInstance().clickLoginButton();

		/*
		 * LoginPage.getInstance().getUSERNAME().sendKeys(Constants.USERNAME);
		 * LoginPage.getInstance().getPASSWORD().sendKeys(Constants.PASSWORD);
		 * LoginPage.getInstance().getLOGIN_BUTTON().click();
		 */

		/*
		 * LoginPage.USERNAME.sendKeys(Constants.USERNAME);
		 * LoginPage.PASSWORD.sendKeys(Constants.PASSWORD);
		 * LoginPage.LOGIN_BUTTON.click();
		 */

	}

	@AfterStep
	public void attachScreenshot(Scenario scenario) {

		if(scenario.isFailed()) {
			byte[] screenshotTaken = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
			scenario.attach(screenshotTaken, "image/png", "error screen");
		}
	}



	@After("@GetCEOName") 
	public void afterScenario_GetCEOName(Scenario scenario)
	{

		if(scenario.isFailed()) { 
			DriverManager.getDriver().quit(); 
		}
	}

	@After("@timesheets") 
	public void afterScenario_timesheets(Scenario scenario)
	{

		if(scenario.isFailed()) { 
			DriverManager.getDriver().quit(); 
		} 
	}



	/*
	 * @After public void afterScenario( ) { DriverManager.getDriver().quit(); }
	 */


	/*public static void lauchBrowser() {

		try {

			switch (Constants.BROWSER) {
			case "chrome":
				LOGGER.info("Launching "+ Constants.BROWSER);
				driver = new ChromeDriver();
				break;
			case "firefox":
				LOGGER.info("Launching "+ Constants.BROWSER);
				driver = new FirefoxDriver();
				break;
			case "opera":
				LOGGER.info("Launching "+ Constants.BROWSER);
				driver = new OperaDriver();
				break;
			default:
				LOGGER.info("Launching "+ Constants.BROWSER);
				driver = new ChromeDriver();
				break;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}*/

}
