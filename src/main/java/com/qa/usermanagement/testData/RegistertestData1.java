package com.qa.usermanagement.testData;

import org.testng.annotations.DataProvider;

import com.qa.usermanagement.utilites.FakeDataGenerator;

public class RegistertestData1 {
FakeDataGenerator fdg1 = new FakeDataGenerator();
	
	@DataProvider(name = "generateData")
	public Object[][] generateData(){
		Object[][] data = new String[1][5];
		data[0][0] = fdg1.getFirstName();
		data[0][1]=fdg1.getLastName();
		data[0][2]=fdg1.getEmailAddress();
		data[0][3]=fdg1.getPassword();
		data[0][4]=fdg1.getConfirmPassword();
		return data;
		
	}
	

}
