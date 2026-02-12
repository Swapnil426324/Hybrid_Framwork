package com.jbk.pages;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.jbk.utilities.SelectUtils;

public class AddUserPage {

	public WebDriver driver = null;
	
	@FindBy(id = "username")
	private WebElement username;
	
	@FindBy(id = "mobile")
	private WebElement mobile;
	
	@FindBy(id = "email")
	private WebElement email;
	
	@FindBy(id = "course")
	private WebElement course;
	
	@FindBy(xpath = "//input[@name='gender']")
	private List<WebElement> gender;
	
	@FindBy(xpath = "//select[@class='form-control']")
	private WebElement state;
	
	@FindBy(id = "password")
	private WebElement password;
	
	@FindBy(xpath = "//button[@id='submit']")
	private WebElement submitBtn;
	
	public AddUserPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void typeUsername(String uname) {
		this.username.sendKeys(uname);
	}
	
	public void typeMobile(String mobile) {
		this.mobile.sendKeys(mobile);
	}
	
	public void typeEmail(String email) {
		this.email.sendKeys(email);
	}
	
	public void typeCourse(String course) {
		this.course.sendKeys(course);
	}
	
	public void selectGender(String gender) {
		SelectUtils.selectGender(this.gender, gender);
	}
	
	public void selectState(String state) {
		SelectUtils.selectByText(this.state, state);
	}
	
	public void typePassword(String pass) {
		this.password.sendKeys(pass);
	}
	
	public void clickSubmitBTN() {
		this.submitBtn.click();
	}
	
	public String addMultipleUser(String uname, String mo, String email, String course, String gender, String state, String pass) {
		typeUsername(uname);
		typeMobile(mo);
		typeEmail(email);
		typeCourse(course);
		selectGender(gender);
		selectState(state);
		typePassword(pass);
		clickSubmitBTN();
		Alert al = driver.switchTo().alert();
		String actualText = al.getText();
		al.accept();
		return actualText;
	}
	
	public String validAddUser() {
		typeUsername("swapnil");
		typeMobile("8989898989");
		typeEmail("swapnil@gmail.com");
		typeCourse("Java");
		selectGender("Female");
		selectState("Maharashtra");
		typePassword("123456");
		clickSubmitBTN();
		Alert al = driver.switchTo().alert();
		String actualText = al.getText();
		al.accept();
		return actualText;
	}
	
	public boolean checkGender() {
		selectGender("Male");
		WebElement ele =driver.findElement(By.xpath("//input[@value='Male']"));
		return ele.isSelected();
	}
	
	public boolean checkState() {
		selectState("Maharashtra");
		WebElement ele =driver.findElement(By.xpath("//option[@value='Maharashtra']"));
		return ele.isSelected();
	}

}
