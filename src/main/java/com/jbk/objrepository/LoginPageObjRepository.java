package com.jbk.objrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPageObjRepository {

	@FindBy(id = "email")
	protected WebElement uname;

	@FindBy(id = "password")
	protected WebElement password;

	@FindBy(xpath = "//button[@type='submit']")
	protected WebElement loginBtn;

	@FindBy(xpath = "//img")
	protected WebElement tkaImage;

	@FindBy(xpath = "//b[text()='TheKiranAcademy']")
	protected WebElement heading;

	@FindBy(xpath = "//h4[starts-with(text(),'JAVA |')]")
	protected WebElement subString;

	@FindBy(id = "email_error")
	protected WebElement emailError;

	@FindBy(id = "password_error")
	protected WebElement passwordError;

	@FindBy(partialLinkText = "Register")
	protected WebElement registerLink;

}
