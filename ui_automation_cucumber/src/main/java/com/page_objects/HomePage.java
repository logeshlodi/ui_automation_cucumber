package com.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.utilities.CommonUtils;

public class HomePage {

	private static HomePage HomeInstance;

	private HomePage() {

	}

	public static HomePage getInstance() {

		if(HomeInstance == null) {
			HomeInstance = new HomePage();
		}
		return HomeInstance;

	}

	@FindBy(xpath = "//a[contains(.,'Directory')]")
	private WebElement DIRECTORY;
	
	@FindBy(xpath = "//a[contains(.,'Time')]")
	private WebElement TIME;

	/*
	 * public WebElement getDIRECTORY() { return DIRECTORY; }
	 */
	
	public void clickDirectory() {
		CommonUtils.getInstance().highlightElement(DIRECTORY);
		DIRECTORY.click();
	}
	
	public void clickTime() {
		CommonUtils.getInstance().highlightElement(TIME);
		TIME.click();
	}

}
