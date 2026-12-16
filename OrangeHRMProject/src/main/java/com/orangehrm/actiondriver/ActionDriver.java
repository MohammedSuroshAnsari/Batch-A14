package com.orangehrm.actiondriver;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.orangehrm.base.BaseClass;
import freemarker.log.Logger;

public class ActionDriver {
private WebDriver driver;
private WebDriverWait wait;
private Object expectedText;
public static final Logger logger=BaseClass.logger;
public ActionDriver(WebDriver driver) {
	this.driver=driver;
	this.wait= new WebDriverWait(driver,Duration.ofSeconds(30));
	logger.info("WebDriver instance is created.");
}
//Method to click an element
public void click(By by) {
	try {
		waitforElementToBeClickable(by);
		driver.findElement(by).click();
		logger.info("Clicked an element");
	} catch (Exception e) {
System.out.println("unable to click element"+e.getMessage());
logger.error("unable to click elements");
}
}
//Method to enter text into input field
public void enterText(By by, String value) {
	try {
		waitforElementToBeVisible(by);
		driver.findElement(by).clear();
		driver.findElement(by).sendKeys(value);
		logger.info("Entered text:" +value);
	} catch (Exception e) {
logger.error("Unable to enter the value:" + e.getMessage());
System.out.println("Unable to enter the value:"+e.getMessage());
}
}
//Method to get text from input field
public String getText(By by) {
	try {
	waitforElementToBeVisible(by);
	return driver.findElement(by).getText();
	} catch (Exception e) {
logger.error("Unable to enter the value:" + e.getMessage());
		System.out.println("Unable to get the text:"+e.getMessage());
		return"";
}
}
//Methods to compare two text
public void compareText(By by) {
	try {
		waitforElementToBeVisible(by);
		String actualText=driver.findElement(by).getText();
if(expectedText.equals(actualText)) {
System.out.println("Text are not matching:"+actualText+" equals "+expectedText);
} else {
System.out.println("Text are not matching:"+actualText+" not equals "+expectedText);
}
} catch (Exception e) {
		logger.error("Unable to enter the value:" + e.getMessage());
System.out.println("Unable to compare texts:"+e.getMessage());
}
}
//Method to check if an element is displayed
public boolean isDisplayed(By by) {
	try {
		waitforElementToBeVisible(by);
		boolean isDisplayed=driver.findElement(by).isDisplayed();
		if(isDisplayed) {
			System.out.println("Element is visible");
			return isDisplayed;
		}else {
			return isDisplayed;
		}
	} catch (Exception e) {
logger.error("Unable to enter the value:" + e.getMessage());
		System.out.println("element is not displayed:"+e.getMessage());
		 return false;
}
}
//Scroll to an element
public void scrollToElement(By by) {
try {
	JavascriptExecutor js=(JavascriptExecutor) driver;
	WebElement element=driver.findElement(by);
	js.executeScript("arguments[0],scrolltoview(true)",element);
} catch (Exception e) {
System.out.println("unable to locate element:"+e.getMessage());
}
}
//Wait for the page to load
public void waitForpageLoad(int timeoutInSec) {
	try {
wait.withTimeout(Duration.ofSeconds(timeoutInSec)).until(WebDriver -> ((JavascriptExecutor)WebDriver).executeScript("return document.readyState").equals("complete"));
System.out.println("page loaded successfully");
	} catch (Exception e) {
		logger.error("Unable to enter the value:" + e.getMessage());
System.out.println("page did not load within" + timeoutInSec + "seconds. Exception:"+e.getMessage());
}
}
//Wait for element to be clickable 
public void waitforElementToBeClickable(By by) {
	try {
	wait.until(ExpectedConditions.elementToBeClickable(by));
	} catch (Exception e) {
		logger.error("Unable to enter the value:" + e.getMessage());		
System.out.println("element is not clickable:"+e.getMessage());
}
}
//Wait for element to be visible
public void waitforElementToBeVisible(By by) {
	try {
wait.until(ExpectedConditions.visibilityOfElementLocated(by));
} catch (Exception e) {
		logger.error("Unable to enter the value:" + e.getMessage());
System.out.println("Element is not visible:"+e.getMessage());
}
}
//Method to get the description of an element using by locator
public String getElementDescription(By locator) {
//Check for null driver or locator to avoid Null Pointer Exception
	if(driver ==null)
		return "driver is null";
	if(locator == null)
		return "locator is null";
	//Find the element using the locator
	WebElement element=driver.findElement(locator);
	//Get Element Attributes
	String name=element.getDomAttribute("name");
	String id=element.getDomAttribute("id");
	String text=element.getText();
	String className=element.getDomAttribute("class");
	String placeholder=element.getDomAttribute("placeholder");
	//Return the description based on element attributes
	if(isNotEmpty(name)) {
		return "Element with name:" + name;
	} else if  (isNotEmpty(id)){
		return "Element with text:" + text;
	}
	return placeholder;
	}
private boolean isNotEmpty(String name) {
return false;
}
}
	



