package com.jbk.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.jbk.objrepository.LoginPageObjRepository;
import com.jbk.utilities.ReadProperties;

public class LoginPage extends LoginPageObjRepository{

	WebDriver driver = null;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void typeUsername(String email) {
		uname.sendKeys(email);
	}

	public void typePassword(String pass) {
		password.sendKeys(pass);
	}

	public void clickSubmit() {
		loginBtn.click();
	}

	public DashboardPage validLogin() {
		typeUsername(ReadProperties.readConfig("username"));
		typePassword(ReadProperties.readConfig("password"));
		clickSubmit();
		return new DashboardPage(driver);
	}

	public boolean checkImage() {
		boolean img = tkaImage.isDisplayed();
		return img;
	}

	public String checkHeading() {
		return heading.getText();
	}

	public String checkSubstring() {
		return subString.getText();
	}

	public String checkEmailError() {
		typeUsername("kiran43657@gmail.com");
		typePassword("123456");
		clickSubmit();
		return emailError.getText();
	}

	public String checkPasswordError() {
		typeUsername("kiran@gmail.com");
		typePassword("123456657");
		clickSubmit();
		return passwordError.getText();
	}

	public boolean checkSubmitBtn() {
		return loginBtn.isEnabled();
	}

	public RegisterPage checkRegisterClick() {
		registerLink.click();
		return new RegisterPage(driver);
	}

	public String checkEmailPlaceholder() {
		String placeholder1 = uname.getDomAttribute("placeholder");
		return placeholder1;
	}

	public String checkPasswordPlaceholder() {
		String placeholder2 = password.getDomAttribute("placeholder");
		return placeholder2;
	}

	public String checkSignInText() {
		return loginBtn.getText();
	}

	public String checkSignInColor() {
		String textColor = loginBtn.getCssValue("color");
		return textColor;
	}

	public String invalidLogin(String email, String pass) {
		typeUsername(email);
		typePassword(pass);
		clickSubmit();
		if (!email.equals("kiran@gmail.com")) {
		    return emailError.getText();
		} else if (email.equals("kiran@gmail.com")) {
		    return passwordError.getText();
		}
		return null;
	}

}
