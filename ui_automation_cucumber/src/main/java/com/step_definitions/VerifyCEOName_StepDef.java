package com.step_definitions;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.support.ui.Select;

import com.constants.Constants;
import com.page_objects.DirectoryPage;
import com.page_objects.HomePage;
import com.page_objects.LoginPage;
import com.utilities.CommonUtils;
import com.webdriver.manager.DriverManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class VerifyCEOName_StepDef {

	private static final Logger LOGGER = LogManager.getLogger(VerifyCEOName_StepDef.class);


	@Given("the user is logged in successfully and is on Home Page")
	public void the_user_is_logged_in_successfully_and_is_on_home_page() {

		try {

			String url = DriverManager.getDriver().getCurrentUrl();

			if(url.contains("Dashboard")) {
				LOGGER.info("the user is logged in successfully and is on Home Page");
			}
		}
		catch (Exception e) {
			LOGGER.error(e);
			CommonUtils.getInstance().takeScreenshot();
			Assert.fail(e.getMessage());
		}

	}

	@When("the user clicks on the directory option from the Menu bar")
	public void the_user_clicks_on_the_directory_option_from_the_menu_bar() {

		try {
			//HomePage.DIRECTORY.click();
			//HomePage.getInstance().getDIRECTORY().click();

			HomePage.getInstance().clickDirectory();
			LOGGER.info("the user clicks on the directory option from the Menu bar");
		}
		catch (Exception e) {
			LOGGER.error(e);
			CommonUtils.getInstance().takeScreenshot();
			Assert.fail(e.getMessage());
		}
	}

	@When("the user selects the job title as {string} from the drop down using {string}")
	public void the_user_selects_the_job_title_as_from_the_drop_down(String jobTitle, String howTo) {

		try {
			//Select selectJob = new Select(DirectoryPage.JOB_TITLE);

			/*
			 * Select selectJob = new Select(DirectoryPage.getInstance().getJOB_TITLE());
			 * selectJob.selectByVisibleText(jobTitle);
			 */

			//DirectoryPage.getInstance().selectJobTitle(jobTitle);
			
			CommonUtils.getInstance().selectFromDropDown(DirectoryPage.getInstance().getJOB_TITLE(), howTo, jobTitle);
			LOGGER.info("the user selects the job title as CEO from the drop down");
		}
		catch (Exception e) {
			LOGGER.error(e);
			CommonUtils.getInstance().takeScreenshot();
			Assert.fail(e.getMessage());
		}
	}

	@When("click the Search button")
	public void click_the_search_button() {

		try {
			//DirectoryPage.SEARCH.click();
			//DirectoryPage.getInstance().getSEARCH().click();

			DirectoryPage.getInstance().clickSearch();
			LOGGER.info("click the Search button");
		}
		catch (Exception e) {
			LOGGER.error(e);
			CommonUtils.getInstance().takeScreenshot();
			Assert.fail(e.getMessage());
		}
	}

	@Then("the user should see the CEO name as {string}")
	public void the_user_should_see_the_ceo_name_as(String expectedName) {

		try {
			//String actualName = DirectoryPage.NAME.getText();
			//String actualName = DirectoryPage.getInstance().getNAME().getText();

			String actualName = DirectoryPage.getInstance().getPersonName();

			if(actualName.equalsIgnoreCase(expectedName)) {
				LOGGER.info("the user should see the CEO name");
			}
		}
		catch (Exception e) {
			LOGGER.error(e);
			CommonUtils.getInstance().takeScreenshot();
			Assert.fail(e.getMessage());
		}
	}
}
