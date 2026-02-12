package com.jbk.test_cases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.jbk.base.TestBase;
import com.jbk.pages.LoginPage;
import com.jbk.pages.RegisterPage;

public class RegisterTest extends TestBase{

	WebDriver driver;
	LoginPage lp = null;
	RegisterPage rp = null;

	@BeforeMethod
	public void setUp() {
		driver = initialization();
		lp = new LoginPage(driver);
		rp = lp.checkRegisterClick();
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@Test
	public void verify_validRegister() {
		Assert.assertEquals(rp.validRegister(), "User registered successfully.");
	}
	
	@Test
	public void verify_NameError() {
		Assert.assertEquals(rp.nameError(), "Please enter Name.");
	}
	
	@Test
	public void verify_MobileError() {
		Assert.assertEquals(rp.mobileError(), "Please enter Mobile.");
	}
	
	@Test
	public void verify_EmailError() {
		Assert.assertEquals(rp.emailError(), "Please enter Email.");
	}
	
	@Test
	public void verify_PasswordError() {
		Assert.assertEquals(rp.passwordError(), "Please enter Password.");
	}
	
	@Test
	public void verify_ButtonEnable() {
		Assert.assertTrue(rp.checkButtonEnable());
	}
	
	@Test
	public void verify_alreadyMemberBtn() {
		rp.checkAlreadyMemberBTN();
		Assert.assertEquals(driver.getTitle(), "JavaByKiran | Log in");
	}
	
	@Test
	public void verify_Header() {
		Assert.assertEquals(rp.checkHeader(), "Java By Kiran");
	}
	
	@Test
	public void verify_SubHeader() {
		Assert.assertEquals(rp.checkSubHeader(), "Register a new membership");
	}
	
	@Test
	public void verify_NamePlaceholder() {
		Assert.assertEquals(rp.checkNamePlaceholder(), "Name");
	}
	
	@Test
	public void verify_MobilePlaceholder() {
		Assert.assertEquals(rp.checkMobilePlaceholder(), "Mobile");
	}
	
	@Test
	public void verify_EmailPlaceholder() {
		Assert.assertEquals(rp.checkEmailPlaceholder(), "Email");
	}
	
	@Test
	public void verify_PasswordPlaceholder() {
		Assert.assertEquals(rp.checkPasswordPlaceholder(), "Password");
	}
	
	@Test
	public void verify_SignBtnColor() {
		Assert.assertEquals(rp.checkSignInBtnColor(), "rgba(255, 255, 255, 1)");
	}
	
	@Test
	public void verify_SignText() {
		Assert.assertEquals(rp.checkSignInText(), "Sign In");
	}
	
	@Test
	public void verify_AlreadyRegisterText() {
		Assert.assertEquals(rp.checkAlreadyRegisterText(), "I already have a membership");
	}
	
	
}
