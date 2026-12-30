package com.BaseClass;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Baseclass {
	
	 	public static WebDriver driver;
	 	public static WebDriverWait wait;

	 	//Baseclass.LaunchBrowser();
	 	//details = new pomclass(driver);
	 	
	 	public static WebDriver LaunchBrowser() {
	 		driver = new ChromeDriver();
	 		driver.get("https://d184w9ylaciaen.cloudfront.net/auth/login");
	 		driver.manage().window().maximize();
	 		driver.manage().deleteAllCookies();
	 		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	 		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	 	     return driver;	
	 	}
	 	
	 	public static void QuitBrowser() {
	 		driver.quit();
	 	 }
	 	
	 	public void sendKeys(WebElement element,String value) {
	 		wait.until(ExpectedConditions.visibilityOf(element));
	 		element.clear();
	 		element.sendKeys(value);
	 		
	 	}
	 	
	 	public void waitForClickable(WebElement element) {
	        wait.until(ExpectedConditions.elementToBeClickable(element));
	    }
	 	
	 	public void getText(WebElement element) {
	 		wait.until(ExpectedConditions.visibilityOf(element));
	 		element.getText();
	 		
	 	}
	 	
	 	public void click(WebElement element) {
	        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	 	}
}
