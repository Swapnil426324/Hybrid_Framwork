package com.jbk.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

	public WebDriver driver=null;
	
	@FindBy(id = "name")
	private WebElement name;
	
	@FindBy(id = "mobile")
	private WebElement mobile;
	
	@FindBy(id = "email")
	private WebElement email;
	
	@FindBy(id = "password")
	private WebElement password;

	@FindBy(xpath = "//button")
	private WebElement signInButton;
	
	@FindBy(id = "name_error")
	private WebElement name_error;
	
	@FindBy(id = "mobile_error")
	private WebElement mobile_error;
	
	@FindBy(id = "email_error")
	private WebElement email_error;
	
	@FindBy(id = "password_error")
	private WebElement password_error;
	
	@FindBy(partialLinkText = "I already")
	private WebElement alreadyMember;
	
	@FindBy(xpath = "//b")
	private WebElement header;
	
	@FindBy(xpath = "//p[@class='login-box-msg']")
	private WebElement subHeader;
	
	public RegisterPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void typeName(String uname) {
		name.sendKeys(uname);
	}
	
	public void typeMobile(String moNo) {
		mobile.sendKeys(moNo);
	}
	
	public void typeEmail(String uEmail) {
		email.sendKeys(uEmail);
	}
	
	public void typePassword(String password) {
		this.password.sendKeys(password);
	}
	
	public void clickSignButton() {
		signInButton.click();
	}	
	
	public String validRegister() {
		typeName("swapnil");
		typeMobile("7788669977");
		typeEmail("swapnil@gmail.com");
		typePassword("123456");
		clickSignButton();
		Alert al = driver.switchTo().alert();
		return al.getText();		
	}
	
	public String nameError() {
		typeName("");
		typeMobile("7788669977");
		typeEmail("swapnil@gmail.com");
		typePassword("123456");
		clickSignButton();
		return name_error.getText();
	}
	
	public String mobileError() {
		typeName("swapnil");
		typeMobile("");
		typeEmail("swapnil@gmail.com");
		typePassword("123456");
		clickSignButton();
		return mobile_error.getText();
	}
	
	public String emailError() {
		typeName("swapnil");
		typeMobile("7678767867");
		typeEmail("");
		typePassword("123456");
		clickSignButton();
		return email_error.getText();
	}
	
	public String passwordError() {
		typeName("swapnil");
		typeMobile("7678767867");
		typeEmail("swapnil@gmail.com");
		typePassword("");
		clickSignButton();
		return password_error.getText();
	}
	
	public boolean checkButtonEnable() {
		return signInButton.isEnabled();
	}
	
	public LoginPage checkAlreadyMemberBTN() {
		alreadyMember.click();
		return new LoginPage(driver);
	}
	
	public String checkHeader() {
		return header.getText();	
	}
	
	public String checkSubHeader() {
		return subHeader.getText();	
	}
	
	public String checkNamePlaceholder() {
		String namePlaceholder = name.getAttribute("placeholder");
		System.out.println("Name Placeholder : "+namePlaceholder);
		return namePlaceholder;
	}
	
	public String checkMobilePlaceholder() {
		String mobilePlaceholder = mobile.getAttribute("placeholder");
		System.out.println("Mobile Placeholder : "+mobilePlaceholder);
		return mobilePlaceholder;
	}
	
	public String checkEmailPlaceholder() {
		String emailPlaceholder = this.email.getAttribute("placeholder");
		System.out.println("Email Placeholder : "+emailPlaceholder);
		return emailPlaceholder;
	}
	
	public String checkPasswordPlaceholder() {
		String passwordPlaceholder = this.password.getAttribute("placeholder");
		System.out.println("Password Placeholder : "+passwordPlaceholder);
		return passwordPlaceholder;
	}
	
	public String checkSignInBtnColor() {
		 String textColor = signInButton.getCssValue("color");
		 return textColor;
	}
	
	public String checkSignInText() {
		 String text = signInButton.getText();
		 System.out.println("Sign In Text : "+text);
		 return text;
	}
	
	public String checkAlreadyRegisterText() {
		 String text = alreadyMember.getText();
		 System.out.println("Already Member Text : "+text);
		 return text;
	}
}
