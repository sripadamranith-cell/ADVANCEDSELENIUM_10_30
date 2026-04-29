package com.qa.usermanagement.listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.usermanagement.broserfactory.BrowserManager;
import com.qa.usermanagement.utilites.CaptureScreenshot;

import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;

public class AllureListeners implements ITestListener{
	
	public void onStart(ITestContext context ) {
		ChainTestListener.log("The test suite" + context.getName() +"is started with execution");
		Allure.step("The test suite" + context.getName() + "is Started With Exceution");
	}
	public void onFinish(ITestContext context ) {
		ChainTestListener.log("The test suite" + context.getName() +"is finished with execution");
		Allure.step("The test suite" + context.getName() + "is finished With Exceution");
	}
	public void onTestStart(ITestContext result ) {
		ChainTestListener.log("The test suite" + result.getName() +"is Started with execution");
		Allure.step("The test suite" + result.getName() + "is Started With Exceution");
	}
	public void onTestSuccess(ITestResult result) {
		ChainTestListener.log("The test case" + result.getName() + " is successfully executed");
		Allure.step("The test case" + result.getName() + " is successfully executed");
	}
	public void onTestFailure(ITestResult result) {
		ChainTestListener.log("The test case" + result.getName() + " is failed during execution & captured screenshot");
		WebDriver driver=BrowserManager.getDriver();
		
		if(driver!=null) {
			CaptureScreenshot.getScreenshotByte(driver); // this works because of @attachment
		}
		
		getTextLog(getTestMethodName(result) + " " + result.getName() + " is failed and attached");
		getTextMsg(getTestMethodName(result) + " " + result.getName() + " is failed and attached");
		Allure.step("The test case" + result.getName() + " is failed from the execution");
	}
public void onTestSkipped(ITestResult result) {
		
		ChainTestListener.log("The test case" + result.getName() + " is skipped from execution");
		Allure.step("The test case" + result.getName() + " is skipped from execution");
	}

public String getTestMethodName(ITestResult result) {
	return result.getMethod().getConstructorOrMethod().getName();
	
}
@Attachment(value ="{0}", type = "text/html")
	public String getTextLog(String htmLog) {
		return htmLog;
	}
	@Attachment(value ="{0}", type = "text/plain")
		public String getTextMsg(String textMsg) {
			return textMsg;
		}
}


