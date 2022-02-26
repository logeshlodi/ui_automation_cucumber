package com.utilities;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.checkerframework.common.reflection.qual.GetClass;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.constants.Constants;
import com.page_objects.DirectoryPage;
import com.page_objects.HomePage;
import com.page_objects.LoginPage;
import com.page_objects.TimesheetPage;
import com.step_definitions.Common_StepDef;
import com.step_definitions.VerifyCEOName_StepDef;
import com.webdriver.manager.DriverManager;

public class CommonUtils {

	private static final Logger LOGGER = LogManager.getLogger(CommonUtils.class);
	
	private static CommonUtils commonUtilsInstance = null;

	private CommonUtils() {

	}

	public static CommonUtils getInstance() {

		if(commonUtilsInstance == null) {
			commonUtilsInstance = new CommonUtils();
		}
		return commonUtilsInstance;

	}

	public void loadProperties() {

		/*
		 * FileReader reader = null; try { reader = new FileReader("config.properties");
		 * } catch (FileNotFoundException e) { // TODO: handle exception
		 * e.printStackTrace(); }
		 */


		Properties properties = new Properties();

		try {
			properties.load(getClass().getResourceAsStream("/config.properties"));
		}
		catch (Exception e) {
			e.printStackTrace();
		}

		/*
		 * try { properties.load(reader); } catch (Exception e) { // TODO: handle
		 * exception }
		 */


		Constants.APP_URL = properties.getProperty("APP_URL");
		Constants.BROWSER = properties.getProperty("BROWSER");
		Constants.USERNAME = properties.getProperty("UserName");
		Constants.PASSWORD = properties.getProperty("Password");

	}

	public void initWebElements( ) {

		PageFactory.initElements(DriverManager.getDriver(), LoginPage.getInstance());
		PageFactory.initElements(DriverManager.getDriver(), HomePage.getInstance());
		PageFactory.initElements(DriverManager.getDriver(), DirectoryPage.getInstance());
		PageFactory.initElements(DriverManager.getDriver(), TimesheetPage.getInstance());


		/*
		 * PageFactory.initElements(DriverManager.getDriver(), LoginPage.class);
		 * PageFactory.initElements(DriverManager.getDriver(), HomePage.class);
		 * PageFactory.initElements(DriverManager.getDriver(), DirectoryPage.class);
		 */
	}

	public void takeScreenshot() {
		File screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.FILE);

		//Copy the file to a location and use try catch block to handle exception
		try {

			// Open the current date and time
			String timestamp = new SimpleDateFormat("dd_MMM_yyyy HH_mm_ss").format(new Date());
			String extension = ".png";
			//FileHandler class is inbuilt in Selenium WebDriver
			//FileHandler.copy(screenshot, new File("Screenshot_"+timestamp+extension));
			FileHandler.copy(screenshot, new File("./ScreenShots\\"+Common_StepDef.getScenarioName()+"_"+timestamp+extension));

		} catch (IOException e) {
			LOGGER.info(e.getMessage());
		}
	}

	public void highlightElement(WebElement element) {
		JavascriptExecutor executor = (JavascriptExecutor) DriverManager.getDriver();
		executor.executeScript("arguments[0].setAttribute('style','border: 3px solid blue');", element);
	}

	public void selectFromDropDown(WebElement dropDown, String howTo, String value ) {

		Select select = new Select(dropDown);

		switch (howTo) {
		case "index":
			select.selectByIndex(Integer.parseInt(value));
			break;
		case "value":
			select.selectByValue(value);
			break;
		case "text":
			select.selectByVisibleText(value);
			break;

		default:
			LOGGER.error("Please provide a valid selection in the feature file. Valid selections are: text, value, index");
			break;
		}

	}
}