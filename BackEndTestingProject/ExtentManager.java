package com.orangehrm.utilities;
import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import org.apache.maven.shared.utils.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
public class ExtentManager {
private static ExtentReports extent;
private static ThreadLocal<ExtentTest> test=new ThreadLocal<>();
private static Map<Long,WebDriver> driverMap=new HashMap<>();
//Initialize the extent report
public static ExtentReports getReporter() {
	if(extent==null) {
String reportPath=System.getProperty("user.dir")+"/src/test/resources/ExtentReport/ExtentReport.html";
ExtentSparkReporter spark=new ExtentSparkReporter(reportPath);
spark.config().setReportName("Automation Test Report");
spark.config().setDocumentTitle("OrangeHRM Report");
spark.config().setTheme(Theme.DARK);
extent= new ExtentReports();
//Adding System information
extent.setSystemInfo("Operating System", System.getProperty("os.name"));
extent.setSystemInfo("Java Version", System.getProperty("Java.version"));
extent.setSystemInfo("User Name", System.getProperty("user.name"));
	}
	return extent;
}
//Start the test
public static ExtentTest startTest(String testName) {
	ExtentTest extentTest=getReporter().createTest(testName);
	test.set(extentTest);
	return extentTest;
}
//End a Test
public static void endTest() {
	getReporter().flush();
}
//Get Current Threads Test

public static ExtentTest getTest() {
	return test.get();
}
//Method to get the name of the current test
public static String getTestName() {
	ExtentTest currentTest=getTest();
	if(currentTest==null) {
		return currentTest.getModel().getName();
	}
	else {
		return "No test is currently active for this thread";
	}
}
//Log a step
public static void logStep(String logMessage) {
	getTest().info("logMessage");
}
//Log a step validation with screenshot
public static void logStepWithScreenshot(WebDriver driver,String logMessage,String screenshotMessage) {
getTest().pass(logMessage);
//Screenshot Method
attachScreenshot(driver,screenshotMessage);
}
//Log Failure
public static void logFailure(WebDriver driver,String logMessage,String screenshotMessage) {
getTest().fail(logMessage);
//Screenshot Method
attachScreenshot(driver,screenshotMessage);
}
//Log a skip
public static void logSkip(String logMessage) {
	getTest().skip(logMessage);
}
//Take a screenshot with date and time in the file
public static String takeScreenshot(WebDriver driver,String screenshotName) {
	TakesScreenshot ts=(TakesScreenshot)driver;
	File src=ts.getScreenshotAs(OutputType.FILE);
	//Format date and time for file name
String timeStamp=new SimpleDateFormat("yyyy-MM-HH-mm-ss").format(new Date(0, 0, 0));
//Saving the screenshot to a file
String destPath=System.getProperty("user.dir")+"/src/test/resources/ExtentReport/screenshots"+screenshotName+"_"+timeStamp+".png";
File finalpath=new File(destPath);
try {
	FileUtils.copyFile(src, finalpath);
} catch (IOException e) {
	e.printStackTrace();
}
//Convert screenshot to Base64 fir embedding in the report
String base64Format=convertToBase64(src);
return base64Format;
}
//Convert screenshot to Base64 format
public static String convertToBase64(File screenshotFile) {
	String base64Format="";
	//Read the file content into a byte array
	byte[] fileContent;
	//Convert the byte array to base64 String
String base64String=Base64.getEncoder().encodeToString(fileContent);
	
try {
byte[]	fileContent=FileUtils.readFileToByteArray(screenshotFile);
	} catch (IOException e) {
	e.printStackTrace();
}
return base64Format=Base64.getEncoder().encodeToString(fileContent);
}
//Attach screenshot to report using Base64
public static void attachScreenshot(WebDriver driver,String message) {
try {
String screenshotBase64=takeScreenshot(driver,getTestName());	
getTest().info(message,com.aventstack.extentreports.MediaEntityBuilder.createScreenCaptureFromBase64String(screenshotBase64).build());
} catch (Exception e) {
	getTest().fail("Failed to attach screenshot:"+message);
	e.printStackTrace();
}
}
//Register WebDriver for current Thread
public static void registerDriver(WebDriver driver) {
	driverMap.put(Thread.currentThread().getId(), driver);
}	
}

