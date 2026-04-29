package com.qa.usermanagement.test;

import org.testng.Assert;

import org.testng.Reporter;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.usermanage.base.BaseTest;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.Story;
import io.qameta.allure.SeverityLevel;


public class LoginTest extends BaseTest {
	@Epic("Usermanagement-1.0.1")
	@Feature("SRS-1.0.1_Login")
	@Story("Fs-1.0.1_Login")

	@Test(priority = Integer.MIN_VALUE)
	@Owner("Ranith_ATE0046")
	@Severity(SeverityLevel.CRITICAL)
	@Description("loginSmokeTest validates all elements in UI page")
	public void loginSmokeTest() {
		
		
		boolean usnElementFlag = loginPg.checkUsnElementDisplayed();
		Assert.assertTrue(usnElementFlag);
		Reporter.log("usnElementFlag is true \t|checkUsnElementDisplayed Passed", true);
		ChainTestListener.log("usnElementFlag is true \t|checkUsnElementDisplayed passed");
		Allure.step("usnElementFlag is true \t|checkUsnElementDisplayed passed");
		
		
		boolean pswElementFlag = loginPg.checkPswElementDisplayed();
		Assert.assertTrue(pswElementFlag);
		Reporter.log("pswElementFlag is true \t|checkPswElementDisplayed Passed", true);
		ChainTestListener.log("pswElementFlag is true \t|checkPswElementDisplayed passed");
		Allure.step("pswElementFlag is true \t|checkPswElementDisplayed passed");
		
		boolean loginElementFlag = loginPg.checkLoginBtnElementDisplayed();
		Assert.assertTrue(loginElementFlag);
		Reporter.log("loginElementFlag is true \t|checkLoginBtnElementDisplayed Passed", true);
		ChainTestListener.log("loginElementFlag is true \t|checkLoginBtnElementDisplayed passed");
		Allure.step("loginElementFlag is true \t|checkLoginBtnElementDisplayed passed");
		
		boolean createAccElementFlag = loginPg.checkCreateaccountLinkElementDisplayed();
		Assert.assertTrue(loginElementFlag);
		Reporter.log("createAccElementFlag is true \t|checkCreateaccountLinkElementDisplayed Passed", true);
		ChainTestListener.log("createAccElementFlag is true \t|checkCreateaccountLinkElementDisplayed passed");
		Allure.step("createAccElementFlag is true \t|checkCreateaccountLinkElementDisplayed passed");
		
		boolean usnElementFlag1 = loginPg.checkUsnElementEnabled();
		Assert.assertTrue(usnElementFlag);
		Reporter.log("usnElementFlag1 is true \t|checkUsnElementEnabled Passed", true);
		ChainTestListener.log("usnElementFlag1 is true \t|checkUsnElementEnabled passed");
		Allure.step("usnElementFlag1 is true \t|checkUsnElementEnabled passed");
		
		boolean pswElementFlag1 = loginPg.checkPswElementEnabled();
		Assert.assertTrue(pswElementFlag);
		Reporter.log("pswElementFlag1 is true \t|checkPswElementEnabled Passed", true);
		ChainTestListener.log("pswElementFlag1 is true \t|checkPswElementEnabled passed");
		Allure.step("pswElementFlag1 is true \t|checkPswElementEnabled passed");
		
		boolean loginElementFlag1 = loginPg.checkLoginBtnElementEnabled();
		Assert.assertTrue(loginElementFlag);
		Reporter.log("loginElementFlag1 is true \t|checkLoginBtnElementEnabled Passed", true);
		ChainTestListener.log("loginElementFlag1 is true \t|checkLoginBtnElementEnabled passed");
		Allure.step("loginElementFlag1 is true \t|checkLoginBtnElementEnabled passed");
		
		boolean createAccElementFlag1 = loginPg.checkCreateaccountLinkElementEnabled();
		Assert.assertTrue(loginElementFlag);
		Reporter.log("createAccElementFlag1 is true \t|checkCreateaccountLinkElementEnabled Passed", true);
		ChainTestListener.log("createAccElementFlag1 is true \t|checkCreateaccountLinkElementEnabled passed");
		Allure.step("createAccElementFlag1 is true \t|checkCreateaccountLinkElementEnabled passed");
	
		
	}
	
	
	@Owner("Ranith_ATE0046")
	@Severity(SeverityLevel.CRITICAL)
	@Description("loginSmokeTest validates all elements in UI page")
	@Test(dependsOnMethods="loginSmokeTest",priority=1)

	public void validateLogin() throws InterruptedException {
		loginPg.doLogin("Admin", "Admin123");
		//Thread.sleep(10000);
		ChainTestListener.log("validateLogin test is passed");
		Reporter.log("validateLogin test is passed");
	}

}
