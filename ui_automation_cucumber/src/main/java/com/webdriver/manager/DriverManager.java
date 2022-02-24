package com.webdriver.manager;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.opera.OperaDriver;

import com.constants.Constants;
import com.step_definitions.Common_StepDef;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.managers.ChromiumDriverManager;

public class DriverManager {

	private static final Logger LOGGER = LogManager.getLogger(DriverManager.class);
	
	private static WebDriver driver = null;
	
	public  static void launchBrowser() {

		try {
			
			switch (Constants.BROWSER) {
			case "chrome":
				WebDriverManager.chromedriver().setup();
				LOGGER.info("Launching "+ Constants.BROWSER);
				driver = new ChromeDriver();
				driver.manage().window().maximize();
				break;
			case "firefox":
				WebDriverManager.firefoxdriver().setup();
				LOGGER.info("Launching "+ Constants.BROWSER);
				driver = new FirefoxDriver();
				driver.manage().window().maximize();
				break;
			case "opera":
				WebDriverManager.operadriver().setup();
				LOGGER.info("Launching "+ Constants.BROWSER);
				driver = new OperaDriver();
				driver.manage().window().maximize();
				break;
			case "edge":
				WebDriverManager.edgedriver().setup();
				LOGGER.info("Launching "+ Constants.BROWSER);
				driver = new EdgeDriver();
				driver.manage().window().maximize();
				break;
			case "chromium":
				WebDriverManager.chromiumdriver().setup();
				LOGGER.info("Launching "+ Constants.BROWSER);
				//driver = new ChromiumDriver();
				driver.manage().window().maximize();
				break;
			default:
				WebDriverManager.chromedriver().setup();
				LOGGER.info("Launching "+ Constants.BROWSER);
				driver = new ChromeDriver();
				driver.manage().window().maximize();
				break;
			}

		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
		
		public static WebDriver getDriver( ) {
			return driver;
		}
}
