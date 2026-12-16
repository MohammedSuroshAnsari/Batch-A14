package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;

public class LoginPage {
private ActionDriver actionDriver;
//Define locators using by class
private By usernameField=By.name("username");
private By passwordField=By.cssSelector("input[type='password']");
private By loginButton=By.xpath("//button[text()=' Login ']");
private By errorMessage=By.xpath("//p[text()='Invalid credentials']");
public LoginPage(WebDriver driver) {
	this.actionDriver=new ActionDriver(driver);
}
public void login(String string, String string2) {
}
}
