package com.qa.usermanagement.pagelayers;

import org.openqa.selenium.WebDriver;

import com.qa.usermanagement.utilites.ElementsActions;

public class BasePage {
	protected WebDriver driver;
	protected ElementsActions elementActions;
	public BasePage(WebDriver driver) {
		this.driver=driver;
		elementActions =new ElementsActions(driver);
	}

}
  