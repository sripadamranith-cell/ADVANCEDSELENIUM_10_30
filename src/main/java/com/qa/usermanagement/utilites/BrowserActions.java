package com.qa.usermanagement.utilites;

import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;

import com.qa.usermanagement.validation.ValuesValidation;

public class BrowserActions extends BaseUtility  {
	
	public BrowserActions(WebDriver driver) {
		super(driver);
		
	}
	public WebElement locateElement(By locator){
		ValuesValidation.validateLocator("locateElements", locator);
		WebElement element = driver.findElement(locator);
		return element;
	}
	public List<WebElement> locateElements(By loctaor) {
		ValuesValidation.validateLocator("locateElement", loctaor);
		List<WebElement> elements = driver.findElements(loctaor);
		return elements;
    }
	public Set<String> getAllTabAddress(){
		Set<String> allTabAddress = driver.getWindowHandles();
		Reporter.log("The tabAddress is\t" + allTabAddress);
		return getAllTabAddress();
	}
	public String getParentTabAddress() {
		String parentTabAddress = driver.getWindowHandle();
		Reporter.log("The parentTabAddress is\t" + parentTabAddress);
		return parentTabAddress;
	}
	public void enterUrl(String url) {
		ValuesValidation.validateStringInput("enterurl", url);
		Reporter.log("The entered url is\t" + url, true);
		driver.get(url);
	}
	public String fetchTitle() {
		String title = driver.getTitle();
		Reporter.log("The page title is\t" + title, true);
		return title;
	}
	public String fetchpageUrl() {
		String PageUrl = driver.getCurrentUrl();
		Reporter.log("The pageUrl is\t" + PageUrl, true);
		return PageUrl;
	}
	public void navigateToPage(String url) {
		ValuesValidation.validateStringInput("navigateToPage", url);
		Reporter.log("The entered Url is\t" + true);
		driver.navigate().to(url);
	}
	public void navigateToBack() {
		driver.navigate().back();
	}
	public void navigateToForward() {
		driver.navigate().back();
	}
	public void refreshPage() {
		driver.navigate().refresh();
	}
	public void maximizeBrowser() {
		driver.manage().window().maximize();
	}
	public void minimizeBrowser() {
		driver.manage().window().minimize();
	}
	public void fullscreenBrowser() {
		driver.manage().window().fullscreen();
	}
	public void closeTab() {
		driver.close();
	}
	public void terminateBrowser() {
		driver.quit();
	}
}
