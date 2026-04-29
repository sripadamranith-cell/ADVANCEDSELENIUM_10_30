package com.qa.usermanagement.pagelayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

public class RegistrationPage extends BasePage {
	By FirstNameTf = By.id("FirstName");
	By LastNameTf = By.id("LastName");
	By EmailTf = By.id("Email");
	By PasswordTf = By.id("Password");
	By RadioBtn = By.id("gender-male");
	By ConfirmPasswordTf = By.id("ConfirmPassword");
	By registerBtn = By.id("register-button");
	By registersuccess = By.xpath("//div[contains(text(),'            Your registration completed')]");
	By registerFaiure = By.xpath("//li[contains(text(),'The specified email already exists')]");
	
	public RegistrationPage (WebDriver driver) {
		super(driver);

}
	public boolean checkFirstNameElement() {
		if(elementActions.checkElementDisplayed("checkFirstNameElement", EmailTf)) {
			Reporter.log("checkUSnElementDisplayed | Passed", true);
			if(elementActions.checkElementenabled("checkFirstNameElement", EmailTf)) {
				Reporter.log("checkFirstNameElement | Passed", true);
				return true;
			}
		}
		return false;
}
	public boolean checkLastNamElement() {
		boolean checkLastNamDisplayed = elementActions.checkElementDisplayed("checkFullnameElement",FirstNameTf );
		boolean checkLastNamEnabled = elementActions.checkElementenabled("checkFullnameElement",FirstNameTf );
		if(!checkLastNamDisplayed) {
			Reporter.log("checkFullnameDisplayed | Failed", true);
		}
		if(!checkLastNamElement()) {
			Reporter.log("checkFullnameEnabled | Failed", true);
		}
		return checkLastNamDisplayed && checkLastNamEnabled;
}
	public boolean checkEmailElement() {
		boolean checkEmailDisplayed = elementActions.checkElementDisplayed("checkEmailElement",FirstNameTf );
		boolean checkEmailEnabled = elementActions.checkElementenabled("checkEmailElement",EmailTf );
		if(!checkEmailDisplayed) {
			Reporter.log("checkFullnameDisplayed | Failed", true);
		}
		if(!checkEmailEnabled) {
			Reporter.log("checkFullnameEnabled | Failed", true);
		}
		return checkEmailDisplayed && checkEmailEnabled;

	}
	public boolean checkPasswordElement() {
		boolean checkPasswordDisplayed = elementActions.checkElementDisplayed("checkPasswordElement",FirstNameTf );
		boolean checkPasswordEnabled = elementActions.checkElementenabled("checkPasswordElement",EmailTf );
		if(!checkPasswordDisplayed) {
			Reporter.log("checkPasswordDisplayed | Failed", true);
		}
		if(!checkPasswordEnabled) {
			Reporter.log("checkPasswordEnabled | Failed", true);
		}
		return checkPasswordDisplayed && checkPasswordEnabled;

	}
	public boolean checkConfirmPasswordElement() {
		boolean checkConfirmPasswordDisplayed = elementActions.checkElementDisplayed("checkConfirmPasswordElement",FirstNameTf );
		boolean checkConfirmPasswordEnabled = elementActions.checkElementenabled("checkConfirmPasswordElement",EmailTf );
		if(!checkConfirmPasswordDisplayed) {
			Reporter.log("checkPasswordDisplayed | Failed", true);
		}
		if(!checkConfirmPasswordEnabled) {
			Reporter.log("checkPasswordEnabled | Failed", true);
		}
		return checkConfirmPasswordDisplayed && checkConfirmPasswordEnabled;

	}
	public boolean checkRadioBtnElement() {
		boolean checkRadioBtnDisplayed = elementActions.checkElementDisplayed("checkRadioBtnElement",FirstNameTf );
		boolean checkRadioBtnEnabled = elementActions.checkElementenabled("checkRadioBtnElement",EmailTf );
		if(!checkRadioBtnDisplayed) {
			Reporter.log("checkPasswordDisplayed | Failed", true);
		}
		if(!checkRadioBtnEnabled) {
			Reporter.log("checkRadioBtnEnabled | Failed", true);
		}
		return checkRadioBtnDisplayed && checkRadioBtnEnabled;

	}
	public boolean checkRegisterElement() {
		boolean checkRegisterDisplayed = elementActions.checkElementDisplayed("checkRegisterElement",FirstNameTf );
		boolean checkRegisterEnabled = elementActions.checkElementenabled("checkRegisterElement",EmailTf );
		if(!checkRegisterDisplayed) {
			Reporter.log("checkRegisterDisplayed | Failed", true);
		}
		if(!checkRegisterEnabled) {
			Reporter.log("checkRegisterEnabled | Failed", true);
		}
		return checkRegisterDisplayed && checkRegisterEnabled;

	}
	
	
	
	public String doRegister(String Firstname, String Lastname, String Email, String Password, String ConfirmPassword) {
		Reporter.log("The entered is:\t+\t"+Firstname+"\t"+Lastname+"\t"+Email+"\t"+Password+"\t"+ConfirmPassword,true);
	elementActions.enterValues(FirstNameTf,Firstname );
	elementActions.enterValues(LastNameTf,Lastname );
	elementActions.enterValues(EmailTf, Email);
	elementActions.enterValues(PasswordTf, Password);
	elementActions.enterValues(ConfirmPasswordTf, ConfirmPassword);
	elementActions.doClick(registerBtn);
	
	
	
	
	boolean res=elementActions.checkElementDisplayed("doRegister", registersuccess);
	if(res) {
		String textvalue = elementActions.fetechElementText("doRegister", registersuccess);
		Reporter.log("The text value of registrationSuccess\t" + textvalue,true );
		return textvalue;
	}else {
		boolean res1 = elementActions.checkElementDisplayed("doRegister", registerFaiure);
		if(res1) {
			String textValue = elementActions.fetechElementText("doRegister", registerFaiure);
			Reporter.log("Text value of registrationFailure is\t" + textValue, true);
			return textValue;
		}
	}
	return "Method executed";
	
	
}
	
}


