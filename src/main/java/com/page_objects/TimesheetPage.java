package com.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.utilities.CommonUtils;

public class TimesheetPage {
	
	private static TimesheetPage TimesheetInstance = null;
	
	public static TimesheetPage getInstance() {

		if(TimesheetInstance == null) {
			TimesheetInstance = new TimesheetPage();
		}
		return TimesheetInstance;

	}
	
	private TimesheetPage() {

	}
	
	@FindBy(xpath="//input[@placeholder='Type for hints...']")
	private WebElement EMPLOYEE_NAME;
	
	@FindBy(xpath="//button[@type='submit'][contains(.,'View')]")
	private WebElement VIEW;
	
	@FindBy(xpath="//div[@class='message warning']")
	private WebElement MESSAGE;	
	
	public void enterEmployeeName(String name) {
		CommonUtils.getInstance().highlightElement(EMPLOYEE_NAME);
		EMPLOYEE_NAME.clear();
		EMPLOYEE_NAME.sendKeys(name);
	}
	
	public void clickView() {
		CommonUtils.getInstance().highlightElement(VIEW);
		VIEW.click();
	}
	
	public String getMessage() {
		CommonUtils.getInstance().highlightElement(MESSAGE);
		return MESSAGE.getText();
	}

}
