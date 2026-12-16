package com.orangehrm.base;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.codehaus.plexus.logging.LoggerManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

//import com.orangehrm.utilities.LoggerManager;

import freemarker.log.Logger;
public class BaseClass {
	public static Properties prop;
	public static WebDriver driver;
public static final Logger logger=null;
//(Logger) LoggerManager.getLogger(BaseClass.class);
@BeforeSuite
	public void loadconfig() throws IOException {
//Load the configuration file
		prop = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
		prop.load(fis);
		logger.info("config.properties file loaded");
	}
	@BeforeMethod
	public void setup() throws IOException {
	System.out.println("Setting up WebDriver for:"+this.getClass().getSimpleName());
	launchBrowser();
	configureBrowser();
	logger.info("WebDriver initialized and Browser Maximized");
	
}
/*
* Initialize the WebDriver based on browser defined in * config.properties file
	 */
private void launchBrowser() {
String browser = prop.getProperty("browser");
if (browser.equalsIgnoreCase("Chrome")) {
driver = new ChromeDriver();
} else if (browser.equalsIgnoreCase("firefox")) {
driver = new FirefoxDriver();
} else if (browser.equalsIgnoreCase("Edge")) {
driver = new EdgeDriver();
} else {
throw new IllegalArgumentException("Browser not supported:" + browser);
		}
}
/*Configure browser settings such as implicit wait, maximize the 
 * *browser and navigate to URL*/
 
	private void configureBrowser() {
		//Implicit wait
int implicitWait = Integer.parseInt(prop.getProperty("implicitwait"));
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
//Maximize the browser
driver.manage().window().maximize();
//Navigate to URL
try {
driver.get(prop.getProperty("url"));
}catch (Exception e) {
System.out.println("Failed to navigate to the URL:"+e.getMessage());
}
}
@AfterMethod
public void tearDown() {
if (driver != null) {
	try {
driver.quit();
}catch (Exception e){
System.out.println("unable to quit the driver:"+e.getMessage());
}
}
}
//Driver getter methods
public WebDriver getDriver() {
	return driver;
}
//Driver setter methods
public void setDriver(WebDriver driver) {
	this.driver=driver;
}
}
 


