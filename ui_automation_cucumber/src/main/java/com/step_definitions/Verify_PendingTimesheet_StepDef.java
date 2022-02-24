package com.step_definitions;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;

import com.page_objects.HomePage;
import com.page_objects.TimesheetPage;
import com.utilities.CommonUtils;
import com.webdriver.manager.DriverManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Verify_PendingTimesheet_StepDef {

	private static Logger LOGGER = LogManager.getLogger(Verify_PendingTimesheet_StepDef.class);

	@Given("the user is on the homepage")
	public void the_user_is_on_the_homepage() {

		try {
			String url = DriverManager.getDriver().getCurrentUrl();

			if(url.contains("Dashboard")) 
			{
				LOGGER.info("the user is on the homepage");
			}
		}catch (Exception e) {
			LOGGER.error(e);
			CommonUtils.getInstance().takeScreenshot();
			Assert.fail(e.getMessage());
		}
	}

	@When("the user clicks on the time option from the menu")
	public void the_user_clicks_on_the_time_option_from_the_menu() {

		try {
			HomePage.getInstance().clickTime();
			LOGGER.info("the user clicks on the time option from the menu");
		}catch (Exception e) {
			LOGGER.error(e);
			CommonUtils.getInstance().takeScreenshot();
			Assert.fail(e.getMessage());
		}
	}

	@When("the user enters the name as {string}")
	public void the_user_enters_the_name_as(String name) {

		try {
			TimesheetPage.getInstance().enterEmployeeName(name);
			LOGGER.info("the user enters the name as John Smith");
		}catch (Exception e) {
			LOGGER.error(e);
			CommonUtils.getInstance().takeScreenshot();
			Assert.fail(e.getMessage());
		}
	}

	@When("clicks on the View button")
	public void clicks_on_the_view_button() {

		try {
			TimesheetPage.getInstance().clickView();
			LOGGER.info("clicks on the View button");
		}catch (Exception e) {
			LOGGER.error(e);
			CommonUtils.getInstance().takeScreenshot();
			Assert.fail(e.getMessage());
		}
	}

	@Then("the user should see the message as {string}")
	public void the_user_should_see_the_message_as(String expectedMessage) {

		try {
			String actualMessage = TimesheetPage.getInstance().getMessage();
			if(expectedMessage.equalsIgnoreCase(actualMessage)) {
				LOGGER.info("Expected message is seen");
			}
		}catch (Exception e) {
			LOGGER.error(e);
			CommonUtils.getInstance().takeScreenshot();
			Assert.fail(e.getMessage());
		}
	}
}
