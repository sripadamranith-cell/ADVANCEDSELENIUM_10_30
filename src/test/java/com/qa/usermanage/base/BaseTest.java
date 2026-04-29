package com.qa.usermanage.base;

import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.usermanagement.broserfactory.BrowserManager;
import com.qa.usermanagement.pagelayers.LoginPage;
import com.qa.usermanagement.pagelayers.RegisterPage;
import com.qa.usermanagement.pagelayers.RegistrationPage;
import com.qa.usermanagement.utilites.BrowserActions;
import com.qa.usermanagement.utilites.CaptureScreenshot;
import com.qa.usermanagement.utilites.ReadConfigFile;

public class BaseTest {
	 WebDriver driver;
	 BrowserActions driverActions;
	protected LoginPage loginPg;
	protected RegisterPage registrationPg;
	protected RegistrationPage registerPg;
	
	private static final Logger logger = LogManager.getLogger(BaseTest.class);
	
	@Parameters({"browserName", "browserHeadLess","browserPrivate"})
	@BeforeClass
	public LoginPage launchApplication(String browserName1, String browserHeadless1, String browserPrivate1) throws IOException{
		
		BrowserManager driverManager = new BrowserManager();
		ReadConfigFile configFile = new ReadConfigFile();
		configFile.setProperty("browserName",browserName1 );
		configFile.setProperty("browserHeadLess",browserHeadless1);;
		configFile.setProperty("browserPrivate",browserPrivate1);
		String browserName = configFile.getProperty("browserName");
		String browserHeadless = configFile.getProperty("browserHeadless");
		String browserPrivate = configFile.getProperty("browserPrivate");
		boolean headlessValue = Boolean.parseBoolean(browserHeadless);
		boolean privateValue = Boolean.parseBoolean(browserPrivate);
		driver = driverManager.initiDriver(browserName,headlessValue,privateValue);
		driverActions = new BrowserActions(driver);
		String url = configFile.getProperty("testUrl");
		driverActions.enterUrl(url);
		logger.info("Browser has been entered with url"+"\t"+url);
		 loginPg = new LoginPage(driver);
		Reporter.log("Terminating browser after all test classes executed", true);
		//registerPg=new RegistrationPage(driver);
		return loginPg;
	}
	
	
	

	@AfterMethod
	public void attachScreenShot(ITestResult result) {
		if(!result.isSuccess()) {
			Reporter.log("The screenshot is captured for failed test\t" + result.getName(),true);
			ChainTestListener.embed(CaptureScreenshot.getScreenshotByte(driver), "image/png");
			logger.info("The screenshot is captured for failed testcase");
		}
	}
	
	@AfterClass(enabled = true)
	public void tearDownBrowser() {
		if(!(driver == null)) {
			Reporter.log("Terminating browser after all test classes executed", true);
			driverActions.terminateBrowser();
			logger.info("Browser is terminated");
		}
	}

}
