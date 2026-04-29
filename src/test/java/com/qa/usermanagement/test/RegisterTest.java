package com.qa.usermanagement.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.usermanage.base.BaseTest;
import com.qa.usermanagement.testData.RegistertestData1;
import com.qa.usermanagement.testData.RegistrationTestData;

public class RegisterTest extends BaseTest{
	@Test(invocationCount = 1,dataProvider="generateData1",dataProviderClass=RegistertestData1.class)
	public void registeruser(String firstname, String lastname, String email, String password, String confirmpassword) {
	String confirmationMsg = registerPg.doRegister(firstname, lastname, email, password, password);
	Assert.assertEquals(confirmationMsg, "Your registration completed ");
}
}
