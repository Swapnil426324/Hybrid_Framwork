package com.jbk.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {
	
	public WebDriver driver=null;

	@FindBy(xpath = "//b[text()='Java By Kiran']")
	WebElement headerText; 
	
	@FindBy(xpath = "//div/div/div/p")
	List<WebElement> middleText; 
	
	@FindBy(xpath = "//h3")
	List<WebElement> courseList; 
	
	@FindBy(xpath = "//a[@class='small-box-footer']")
	List<WebElement> moreInfo; 
	
	@FindBy(xpath = "//li/a/span")
	List<WebElement> sideList; 
	
	@FindBy(linkText = "Users")  
	WebElement usersBtn;
	
	@FindBy(tagName = "strong")  
	WebElement footerText1;
	
	@FindBy(xpath = "//div[@class='pull-right hidden-xs']")  
	WebElement footerText2;

	public DashboardPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	// for header
	public boolean checkHeader() {
		boolean haeder = headerText.isDisplayed();
		return haeder;
	}
	
	//for course list
	public ArrayList<String> actualCourseList() {
		    ArrayList<String> actualCourse = new ArrayList<String>(); 
	        for (WebElement allCourse : courseList) {
	        	String course = allCourse.getText();
	        	actualCourse.add(course);
			}
			return actualCourse;
	}
	
//	public ArrayList<String> exceptedCourseList() { 
//		ArrayList<String> exceptedCourse = new ArrayList<String>(); 
//        exceptedCourse.add("Selenium");
//        exceptedCourse.add("Java / J2EE");
//        exceptedCourse.add("Python");
//        exceptedCourse.add("Php");
// 		return exceptedCourse;
//    }
	
	// click more info
	public void moreinfoClick() {
		for (WebElement element : moreInfo) {
			element.click();
		}
	}
	
	//for middle text
	public ArrayList<String> actualMiddleText() {
		ArrayList<String> actualMiddle = new ArrayList<String>(); 
		for (WebElement element : middleText) {
			 String text = element.getText();
			 actualMiddle.add(text);
		}
		return actualMiddle;
	}
	
	public ArrayList<String> expectedMiddleText() { 
		ArrayList<String> expMiddleText = new ArrayList<String>(); 
		expMiddleText.add("Automation Testing");
		expMiddleText.add("Software Development");
        expMiddleText.add("Data Science");
        expMiddleText.add("Web Development");
 		return expMiddleText;
    }
	
	//for side bar
	public ArrayList<String> actualMainNavigation() {
		ArrayList<String> actualList = new ArrayList<String>(); 
		for (WebElement element : sideList) {
			 String text = element.getText();
			 actualList.add(text);
			 System.out.println(actualList+" ");
		}
		return actualList;
	}
	
	
//	public ArrayList<String> expcetedSideBar() {
//		ArrayList<String> exceptedBar= new ArrayList<String>(); 
//		exceptedBar.add("Dashboard");
//		exceptedBar.add("Users");
//		exceptedBar.add("Operators");
//		exceptedBar.add("Useful Links");
//		exceptedBar.add("Downloads");
//		exceptedBar.add("Logout");
// 		return exceptedBar;
//	}
	
	public UserPage clickUser() {
		usersBtn.click();
		return new UserPage(driver);
	}
	
	public String footerText_01() {
		return footerText1.getText();
	}
	
	public String footerText_02() {
		return footerText2.getText();
	}

	
}


