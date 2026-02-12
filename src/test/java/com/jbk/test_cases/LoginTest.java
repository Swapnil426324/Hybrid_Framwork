package com.jbk.test_cases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.jbk.base.TestBase;
import com.jbk.pages.LoginPage;
import com.jbk.utilities.ReadExcel;

public class LoginTest extends TestBase {

	WebDriver driver;
	LoginPage lp;

	@BeforeMethod
	public void setUp() {
		driver = initialization();
//		lp = new LoginPage(driver);
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	
	@Test
	public void verifyImg() {
		Assert.assertTrue(lp.checkImage());
	}
	
	@Test
	public void verifyHeading() {
		String actualHeading = lp.checkHeading();
		String expectedHeading = "TheKiranAcademy";
		Assert.assertEquals(actualHeading, expectedHeading);
	}
	
	@Test
	public void verifySubString() {
		String actualSubstring = lp.checkSubstring();
		String expectedSubstring= "JAVA | SELENIUM | PYTHON | AWS | SALESFORCE";
		Assert.assertEquals(actualSubstring, expectedSubstring);
	}
	
	@Test
	public void verifyEmailError() {
		Assert.assertEquals(lp.checkEmailError(), "Please enter email as kiran@gmail.com");
	}
	
	@Test
	public void verifyPasswordError() {
		Assert.assertEquals(lp.checkPasswordError(), "Please enter password 123456");
	}
	
	@Test
	public void verifySubmitButton() {
		Assert.assertTrue(lp.checkSubmitBtn());
	}

	@Test
	public void verifyValidLogin() {
		lp.validLogin();
		Assert.assertEquals(driver.getTitle(), "JavaByKiran | Dashboard");
	}

	@Test
	public void verifyRegisterClick() {
	    lp.checkRegisterClick();
		Assert.assertEquals(driver.getTitle(), "JavaByKiran | Registration Page");
	}
	
	@Test
	public void verifyEmailPlaceholder() {
		Assert.assertTrue(lp.checkEmailPlaceholder().equals("Email"));
	}
	
	@Test
	public void verifyPasswordPlaceholder() {
		Assert.assertEquals(lp.checkPasswordPlaceholder(),"Password");
	}
	
	@Test
	public void verifySignInText() {
		Assert.assertEquals(lp.checkSignInText(),"Sign In");
	}
	
	@Test
	public void verifySignInColor() {
		Assert.assertEquals(lp.checkSignInColor(),"rgba(255, 255, 255, 1)");
	}
	
	@Test(dataProvider = "testData")
	public void verify_loginTestWithData(String email, String pass, String isSuccuss) {
		if (isSuccuss.equals("1")) {
			Assert.assertEquals(lp.invalidLogin(email, pass), "Please enter email as kiran@gmail.com");
		} else if (isSuccuss.equals("2")) {
			Assert.assertEquals(lp.invalidLogin(email, pass), "Please enter password 123456");
		} 	
	}
	
	@DataProvider
	String[][] testData() throws Exception {
		return ReadExcel.excelRead("LoginData", "loginPage");
	}
}
