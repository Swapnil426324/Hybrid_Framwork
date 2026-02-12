package com.jbk.test_cases;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.jbk.base.TestBase;
import com.jbk.pages.DashboardPage;
import com.jbk.pages.LoginPage;
import com.jbk.utilities.ExcelUtils;

public class DashboardTest extends TestBase{

	WebDriver driver;
	LoginPage lp = null;
	DashboardPage dp;

	@BeforeClass
	public void setUp() {
		driver = initialization();
		lp = new LoginPage(driver);
		dp = lp.validLogin();
	}

	@AfterClass
	public void tearDown() {
		driver.quit();
	}

	@Test(priority = 1)
	public void verify_Header() {
		boolean header = dp.checkHeader();
		Assert.assertTrue(header);
	}
	
	@Test(priority = 2)
	public void verify_Courses() {
		ArrayList<String> actualText = dp.actualCourseList();
		ArrayList<String> expectedText = new ArrayList<String>();
		for(int i=1;i<5;i++) {
			for(int j=0;j<1;j++) {
				expectedText.add(ExcelUtils.excelRead("LoginData", "DashboardPage", i, j));
				System.out.println("expectedText "+expectedText+" ");
			}
		}
		Assert.assertEquals(actualText, expectedText);
	}
	
	@Test(priority = 3)
	public void verify_MiddleText() {
		Assert.assertEquals(dp.actualMiddleText(), dp.expectedMiddleText());
	}
	
	@Test(priority = 4)
	public void verify_clickMoreInfo() {
		dp.moreinfoClick();
	}
	
	@Test(priority = 5)
	public void verify_MainNavigation() {
		ArrayList<String> actualMainNavigation = dp.actualMainNavigation();
		
		ArrayList<String> expectedMainNavigation = new ArrayList<String>();
		for(int i=7;i<13;i++) {
			for(int j=0;j<1;j++) {
				expectedMainNavigation.add(ExcelUtils.excelRead("LoginData", "DashboardPage", i, j));
			}
		}
		Assert.assertEquals(actualMainNavigation, expectedMainNavigation);
	}
	
	@Test(priority = 6)
	public void verify_UsersClickLink() {
		dp.clickUser();
		Assert.assertEquals(driver.getTitle(), "JavaByKiran | User");
	}
	
	@Test(priority = 7)
	public void verify_FooterTextCheck_01() {
		String text = dp.footerText_01();
		System.out.println(text);
		Assert.assertEquals(text, "Copyright © 2005-2019 JavaByKiran. All rights reserved.");
	}
	
	@Test(priority = 8)
	public void verify_FooterTextCheck_02() {
		String text = dp.footerText_02();
		Assert.assertEquals(text, "Design for Selenium Automation Test V 2.3.0");
	}
}
