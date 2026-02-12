package com.jbk.test_cases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.dp.classes.DataProviderClass;
import com.jbk.base.TestBase;
import com.jbk.pages.AddUserPage;
import com.jbk.pages.DashboardPage;
import com.jbk.pages.LoginPage;
import com.jbk.pages.UserPage;

public class AddUserTest extends TestBase{

	WebDriver driver;
	LoginPage lp=null;
	DashboardPage dp=null;
	UserPage up=null;
	AddUserPage aup = null;

	@BeforeMethod
	public void setUp() {
		driver = initialization();
		lp = new LoginPage(driver);
		dp = lp.validLogin();
		up = dp.clickUser();
		aup = up.checkAddUserClick();	
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@Test(priority = 1)
	public void verify_ValidAddUser() {
		Assert.assertEquals(aup.validAddUser(), "User Added Successfully. You can not see added user.");		
	}
	
	@Test(priority = 2)
	public void verify_CheckGender() {
		Assert.assertTrue(aup.checkGender());		
	}
	
	@Test(priority = 3)
	public void verify_CheckState() {
		Assert.assertTrue(aup.checkState());		
	}
	
	@Test(priority = 4,dataProviderClass = DataProviderClass.class, dataProvider = "userData")
	public void verify_multipleUser(String uname, String mo, String email, String course, String gender, String state, String pass) {
		Assert.assertEquals(aup.addMultipleUser(uname, mo, email, course, gender, state, pass), "User Added Successfully. You can not see added user.");
	}
	
}
