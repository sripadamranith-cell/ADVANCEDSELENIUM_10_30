package com.qa.usermanagement.pagelayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;

import io.qameta.allure.Step;

public class RegisterPage extends BasePage {
	private WebDriver driver;
	 By usnTf = By.id("username");
	 By fullnameTf = By.id("fullname");
	 By emailTf = By.id("email");
	 By pswTf = By.id("password");
	 By registerBtn = By.id("submit");
	 By loginlink = By.id("link-register-to-login");
	 By registrationSuccess = By.id("registration-success-message");
	 By registrationFailure = By.id("registration-success-message");
	
	public RegisterPage(WebDriver driver) {
		super(driver);
	}
	@Step("checkUSnElement")
	public boolean checkUSnElement() {
		if(elementActions.checkElementDisplayed("checkUSnElement", usnTf)) {
			Reporter.log("checkUSnElementDisplayed | Passed", true);
			if(elementActions.checkElementenabled("checkUSnElement", usnTf)) {
				Reporter.log("checkUSnElement | Passed", true);
				return true;
			}
		}
		return false;
	}
	@Step("checkFullnameElement")
	public boolean checkFullnameElement() {
		boolean checkFullnameDisplayed = elementActions.checkElementDisplayed("checkFullnameElement",fullnameTf);
		boolean checkFullnameEnabled = elementActions.checkElementenabled("checkFullnameElement",fullnameTf);
		if(!checkFullnameDisplayed) {
			Reporter.log("checkFullnameDisplayed | Failed", true);
		}
		if(!checkFullnameElement()) {
			Reporter.log("checkFullnameEnabled | Failed", true);
		}
		return checkFullnameDisplayed && checkFullnameEnabled;

	}
	@Step("checkEmailElement")
	public boolean checkEmailElement() {
		boolean checkEmailDisplayed = elementActions.checkElementDisplayed("checkEmailElement",emailTf );
		boolean checkEmailEnabled = elementActions.checkElementenabled("checkEmailElement",emailTf );
		if(!checkEmailDisplayed) {
			Reporter.log("checkFullnameDisplayed | Failed", true);
		}
		if(!checkEmailEnabled) {
			Reporter.log("checkFullnameEnabled | Failed", true);
		}
		return checkEmailDisplayed && checkEmailEnabled;

	}
	@Step("checkPasswordElement")
	public boolean checkPasswordElement() {
		boolean checkPasswordDisplayed = elementActions.checkElementDisplayed("checkPasswordElement",pswTf );
		boolean checkPasswordEnabled = elementActions.checkElementenabled("checkPasswordElement",pswTf );
		if(!checkPasswordDisplayed) {
			Reporter.log("checkPasswordDisplayed | Failed", true);
		}
		if(!checkPasswordEnabled) {
			Reporter.log("checkPasswordEnabled | Failed", true);
		}
		return checkPasswordDisplayed && checkPasswordEnabled;

	}
	@Step("checkRegisterElement")
	public boolean checkRegisterElement() {
		boolean checkRegisterDisplayed = elementActions.checkElementDisplayed("checkRegisterElement",registerBtn );
		boolean checkRegisterEnabled = elementActions.checkElementenabled("checkRegisterElement",registerBtn );
		if(!checkRegisterDisplayed) {
			Reporter.log("checkRegisterDisplayed | Failed", true);
		}
		if(!checkRegisterEnabled) {
			Reporter.log("checkRegisterEnabled | Failed", true);
		}
		return checkRegisterDisplayed && checkRegisterEnabled;

	}
	@Step("checkLoginElement")
	public boolean checkLoginElement() {
		boolean checkLoginDisplayed = elementActions.checkElementDisplayed("checkLoginElement",loginlink );
		boolean checkLoginEnabled = elementActions.checkElementenabled("checkLoginElement",loginlink );
		if(!checkLoginDisplayed) {
			Reporter.log("checkLoginDisplayed | Failed", true);
		}
		if(!checkLoginEnabled) {
			Reporter.log("checkLoginEnabled | Failed", true);
		}
		return checkLoginDisplayed && checkLoginEnabled;

	}
	
	
	 
			public String doRegister(String userName, String fullname, String email, String password ) {
				Reporter.log("The entered is:\t+\t"+userName+"\t"+fullname+"\t"+email+"\t"+password,true);
			elementActions.enterValues(usnTf,userName );
			elementActions.enterValues(fullnameTf,fullname );
			elementActions.enterValues(emailTf, email);
			elementActions.enterValues(pswTf, password);
			elementActions.doClick(registerBtn);
			
			boolean res=elementActions.checkElementDisplayed("doRegister", registrationSuccess);
			if(res) {
				String textvalue = elementActions.fetechElementText("doRegister", registrationSuccess);
				Reporter.log("The text value of registrationSuccess\t" + textvalue,true );
				return textvalue;
			}else {
				boolean res1 = elementActions.checkElementDisplayed("doRegister", registrationFailure);
				if(res1) {
					String textValue = elementActions.fetechElementText("doRegister", registrationFailure);
					Reporter.log("Text value of registrationFailure is\t" + textValue, true);
					return textValue;
				}
			}
			return "Method executed";
			
			
       }
}
