package com.jbk.pages;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.jbk.utilities.ExcelUtils;

public class UserPage {

	public WebDriver driver = null;

	@FindBy(tagName = "tr")
	List<WebElement> allRows;
	
	@FindBy(tagName = "th")
	List<WebElement> rows;
	
	@FindBy(xpath = "//td[3]")
	List<WebElement> emailColumn;
	
	@FindBy(xpath = "//td[2]")
	List<WebElement> usernames;
	
	@FindBy(xpath = "//td[6]")
	List<WebElement> genders;
	
	@FindBy(xpath = "//button[text()='Add User']")
	WebElement addUserClick;

	public UserPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public boolean verifyTable() {
		List<WebElement> list = null;
		List<String> actualList = new ArrayList<String>();
		for (WebElement row : allRows) {		
			if (allRows.indexOf(row) == 0) {				
				list = row.findElements(By.tagName("th"));
			} else {
				list = row.findElements(By.tagName("td"));
			}
			for (WebElement data : list) {
				actualList.add(data.getText());
			}
		}
		
		List<String> expectedList = new ArrayList<String>();
		for(int i=0;i<5;i++) {
			for(int j=0;j<8;j++) {
				expectedList.add(ExcelUtils.excelRead("LoginData", "UserPage", i, j));
			}
		}
		System.out.println("ActualList "+actualList);
		System.out.println("ExpectedList "+expectedList);
		if(actualList.equals(expectedList)) {
			return true;
		}
		return false;
	}
	
	
	
	public boolean verifyEmailCode() {
		for(WebElement emailCol:emailColumn) {
			String emailText = emailCol.getText();
			if(emailText.contains("@gmail.com")) 
				return true;
			else 
				return false;
		}
		return false;		
	}
	
	
	public List<String> actualUnameGender() {
		HashMap<Integer, List<String>> actualHm = new HashMap<Integer, List<String>>();
		int i;
		List<String> al = null ;
		for ( i = 0; i < usernames.size(); i++) {
			String uname = usernames.get(i).getText();
			String gender = genders.get(i).getText();
            al = new ArrayList<String>();
			al.add(uname);
			al.add(gender);
			
		}
		return actualHm.put(i, al);	
	}
	
	public List<String> expectedUnameGender() {
		int j=0;
		List<String> al = null;
		HashMap<Integer, List<String>> expHm = new HashMap<Integer, List<String>>();
		for(j=1 ;j<4;j++) {
			String uname = ExcelUtils.excelRead("LoginData", "UserPage", j, 1);
			String gender = ExcelUtils.excelRead("LoginData", "UserPage",j, 5);
			al = new ArrayList<String>();
			al.add(uname);
			al.add(gender);
			//expHm.put(j-1, al);
		}
		return expHm.put(j-1, al);
	}
	
	
	public void printMaleUser() {
		for(int i=0;i<5;i++) {
			String data = ExcelUtils.excelRead("LoginData", "UserPage",i, 5);
			if(data.equals("Male")) {
				System.out.println(ExcelUtils.excelRead("LoginData", "UserPage",i, 1));
			}
		}
	}


	public AddUserPage checkAddUserClick() {
		addUserClick.click();
		return new AddUserPage(driver);
	}

}
