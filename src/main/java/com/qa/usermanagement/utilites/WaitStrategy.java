package com.qa.usermanagement.utilites;

import java.time.Duration;

import org.jspecify.annotations.NonNull;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class WaitStrategy {
	
	
	private FluentWait<WebDriver> fluentWait;
	public WaitStrategy(WebDriver driver) {
	 fluentWait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10))
			.pollingEvery(Duration.ofSeconds(1)).ignoring(Exception .class);
	}
	public WebElement checkForElementPresence(By Locator) {
	   return  fluentWait.until(ExpectedConditions.presenceOfElementLocated(Locator));
	}
	public WebElement waitForVisibility(By Locator) {
      return fluentWait.until(ExpectedConditions.visibilityOfElementLocated(Locator));
   }
	public WebElement waitForClickable(By Locator) {
	      return fluentWait.until(ExpectedConditions.elementToBeClickable(Locator));
	   }
	public Boolean checkTitles(String inputTitle) {
	      return fluentWait.until(ExpectedConditions.titleContains(inputTitle));
	   }
	public Boolean checkUrl(String inputurl) {
	      return fluentWait.until(ExpectedConditions.urlContains(inputurl));
	   }
	
	
	
	
}