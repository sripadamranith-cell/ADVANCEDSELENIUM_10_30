package com.qa.usermanagement.pagelayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;

import com.qa.usermanagement.utilites.ElementsActions;

import io.qameta.allure.Step;

public class LoginPage extends BasePage{
	
	final private By usnTf= By.id("username");
	final private By passwordTf= By.id("password");
	final private By loginBtn = By.id("button-login-submit");
	final private By CreateaccountLink = By.id("link-login-to-register");
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	@Step("checkUsnElementDisplayed")
	public boolean checkUsnElementDisplayed() {
		return elementActions.checkElementDisplayed("checkUsnElementDisplayed", usnTf);
	}
	@Step("checkPswElementDisplayed")
	public boolean checkPswElementDisplayed() {
		return elementActions.checkElementDisplayed("checkPswElementDisplayed", passwordTf);
	}
	@Step("checkLoginBtnElementDisplayed")
	public boolean checkLoginBtnElementDisplayed() {
		return elementActions.checkElementDisplayed("checkLoginElementDisplayed", loginBtn);
	}
	@Step("checkCreateaccountLinkElementDisplayed")
	public boolean checkCreateaccountLinkElementDisplayed() {
		return elementActions.checkElementDisplayed("checkCreateaccountLinkElementDisplayed", CreateaccountLink);
	}
	@Step("checkUsnElementEnabled")
	public boolean checkUsnElementEnabled() {
		return elementActions.checkElementDisplayed("checkUsnElementEnabled", usnTf);
	}
	@Step("checkPswElementEnabled")
	public boolean checkPswElementEnabled() {
		return elementActions.checkElementDisplayed("checkPswElementEnabled", passwordTf);
	}
	@Step("checkLoginBtnElementEnabled")
	public boolean checkLoginBtnElementEnabled() {
		return elementActions.checkElementDisplayed("checkLoginBtnElementEnabled", loginBtn);
	}
	@Step("checkCreateaccountLinkElementEnabled")
	public boolean checkCreateaccountLinkElementEnabled() {
		return elementActions
				.checkElementDisplayed("checkCreateaccountLinkElementEnabled", CreateaccountLink);
	}
	
		
	public void doLogin(String usn, String psw) {

		elementActions.enterValues(usnTf, usn);
		elementActions.enterValues(passwordTf, psw);
		elementActions.doClick(loginBtn);


	}
	public RegisterPage navigateToRegistrationPage() {
		elementActions.doClick(CreateaccountLink);
		return new RegisterPage(driver);
	}
	
	

	}

	
