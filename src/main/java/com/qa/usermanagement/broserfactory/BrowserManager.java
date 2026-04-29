package com.qa.usermanagement.broserfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;

import com.qa.usermanagement.errors_exceptionmsg.ErrorMessages;
import com.qa.usermanagement.exceptions.FrameworkExceptions;

public class BrowserManager {
	static ThreadLocal<WebDriver> localDriver = new ThreadLocal<WebDriver>();
	
	   public WebDriver initiDriver(String browserName, boolean headlessValue, boolean privateValue) {
    	    browserName = browserName.toLowerCase().trim();
    	    Reporter.log(ErrorMessages.passedBrowserName + browserName,true);
    	    switch (browserName) {
			case "chrome":
				localDriver.set(new ChromeDriver());
				break;
			case "firefox":
				localDriver.set(new FirefoxDriver());
				break;
			case "edge":
				localDriver.set(new EdgeDriver());
				break;

			default:
				Reporter.log(ErrorMessages.invalidBrowserMsg + browserName, true);
				throw new FrameworkExceptions(ErrorMessages.inavlidBrowserException);
				
			}
    	    return getDriver();
       }
	 public static WebDriver getDriver() {
		 return localDriver.get();
	 }
}
