package com.jbk.test_cases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.jbk.base.TestBase;
import com.jbk.pages.DashboardPage;
import com.jbk.pages.LoginPage;
import com.jbk.pages.UserPage;

public class UserTest extends TestBase{

	WebDriver driver;
	LoginPage lp=null;
	DashboardPage dp=null;
	UserPage up=null;

	@BeforeMethod
	public void setUp() {
		driver = initialization();
		lp = new LoginPage(driver);
		dp = lp.validLogin();
		up = dp.clickUser();
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@Test(priority = 1)
	public void verifyUserTable() {
		Assert.assertTrue(up.verifyTable());
	}
	
	@Test(priority = 2)
	public void verifyEmailCode() {
		Assert.assertTrue(up.verifyEmailCode());
	}
	
	@Test(priority = 3)
	public void verifyGenderAndUname() {
		Assert.assertEquals(up.actualUnameGender(), up.expectedUnameGender());
	}
	
	@Test(priority = 4)
	public void verifyPrintMaleUser() {
		up.printMaleUser();
	}
	
	@Test(priority = 5)
	public void verifyAddUser() {
		up.checkAddUserClick();
		Assert.assertEquals(driver.getTitle(), "JavaByKiran | Add User");
	}
}
