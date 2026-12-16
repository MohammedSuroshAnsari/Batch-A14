package com.orangehrm.test;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
public class LoginPageTest extends BaseClass {
	private LoginPage loginpage;
	private HomePage homepage;
	@BeforeMethod
	public void setupPages() {
		loginpage= new LoginPage(getDriver());
		homepage=new HomePage(getDriver());
	}
	public void verifyvalidLoginTest() {
loginpage.login("admin","admin123");
Assert.assertEquals(homepage.isAdminTabVisible(),"Admin tab should be visible");
homepage.logoout();
}
}
