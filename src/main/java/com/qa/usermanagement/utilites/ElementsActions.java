package com.qa.usermanagement.utilites;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.usermanagement.errors_exceptionmsg.ErrorMessages;
import com.qa.usermanagement.exceptions.Elementexceptions;
import com.qa.usermanagement.validation.ValuesValidation;

public class ElementsActions extends  BaseUtility{
	public ElementsActions(WebDriver driver) {
		super(driver);
	}
	
	public void doClick(By locator) {
		ValuesValidation.validateLocator("doClick", locator);
		try {
		fluentWait.waitForClickable(locator).click();
		}catch(Exception e) {
			throw new Elementexceptions(ErrorMessages.doClickException);
		}
	}
	public void enterValues(By locator, String input) {
		ValuesValidation.validateLocator("enterValues", locator);
		ValuesValidation.validateStringInput("enterValues", input);
		try {
		fluentWait.waitForVisibility(locator).clear();
		fluentWait.waitForVisibility(locator).sendKeys(input);
		}catch(Exception e) {
			throw new Elementexceptions(ErrorMessages.enterValuesException);
		}
	}
	public void clearValues(By locator, String input) {
		ValuesValidation.validateLocator("clearValues", locator);

		try {
		fluentWait.waitForVisibility(locator).clear();
		}catch(Exception e) {
			throw new Elementexceptions(ErrorMessages.enterValuesException);
		}
	}
	
	
	public  boolean checkElementDisplayed(String methodName, By locator) {
	ValuesValidation.validateLocator(methodName, locator);
	try {
		return fluentWait.waitForVisibility(locator).isDisplayed();
	}catch (Exception e) {
		throw new Elementexceptions(ErrorMessages.checkElementDisplayedException);
	}
	}
	public boolean checkElementenabled(String methodName, By locator) {
		ValuesValidation.validateLocator(methodName, locator);
		try {
		return fluentWait.waitForVisibility(locator).isEnabled();
		}catch(Exception e){
			throw new Elementexceptions(ErrorMessages.checkElementenabledException);

		}
			
		}
	public boolean checkElementSelected(String methodName, By locator) {
		ValuesValidation.validateLocator(methodName, locator);
		try {
			return fluentWait.waitForVisibility(locator).isSelected();

		}catch(Exception e){
			throw new Elementexceptions(ErrorMessages.checkElementSelectedException);

		}
		}
	public String fetechElementText(String methodName, By locator) {
		ValuesValidation.validateLocator(methodName, locator);
		try {
			return fluentWait.waitForVisibility(locator).getText();

			
		}
		catch(Exception e){
			throw new Elementexceptions(ErrorMessages.fetechElementTextException);

		}
		}
}
