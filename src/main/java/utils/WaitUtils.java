package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils extends WebDriverFactory {
	
	
	public WaitUtils(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	
	  private static WebDriverWait getWait() {
	        return new WebDriverWait(driver, Duration.ofSeconds(10));
	    }
	  
	  public static WebElement waitForElementToBeClickable(WebElement element) {
	        return getWait().until(ExpectedConditions.elementToBeClickable(element));
	    }

	    // Overload 2 - Wait for By locator
	    public static WebElement waitForElementToBeClickable(By locator) {
	        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
	    }
	    
	    // Wait for visibility of WebElement
	    public static WebElement waitForVisibility(WebElement element) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        return wait.until(ExpectedConditions.visibilityOf(element));
	    }

	    // Wait for visibility using By locator
	    public static WebElement waitForVisibility(By locator) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	    }
	    
	    public static void waitAndClick(WebElement element) {
	        new WebDriverWait(driver, Duration.ofSeconds(10))
	            .until(ExpectedConditions.elementToBeClickable(element))
	            .click();
	    }

	    // Overload for By locator
	    public static void waitAndClick(By locator) {
	        WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
	            .until(ExpectedConditions.elementToBeClickable(locator));
	        element.click();
	    }
	    
	    public static void scrollIntoView(WebDriver driver, WebElement element) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
	    }

	    public static void clickUsingJS(WebDriver driver, WebElement element) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	    }
	    
	    public static void waitForListPresence(WebDriver driver, By locator, int seconds) {
	        new WebDriverWait(driver, Duration.ofSeconds(seconds))
	            .until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
	    }
	    public static WebElement waitForElementToBeClickable(WebDriver driver, By locator) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        return wait.until(ExpectedConditions.elementToBeClickable(locator));
	    }
	    
	   
}





