package com.orangehrm.test;
import com.orangehrm.base.BaseClass;
public class DummyClass extends BaseClass {
	public void dummyTest() {
String title=driver.getTitle();
assert title.equals("OrangeHRM"):"Test failed- Title is not matching";
System.out.println("Test passed - Title is matching");		
	}
	}
