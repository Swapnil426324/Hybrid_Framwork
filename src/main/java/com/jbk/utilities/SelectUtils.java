package com.jbk.utilities;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SelectUtils {

	public static void selectByText(WebElement element, String text) {
		Select select = new Select(element);
		select.selectByVisibleText(text);
	}
	
	
	public static void selectGender(List<WebElement> lists, String text) {
		for (WebElement rd : lists) {
			if (rd.getAttribute("value").equals(text)) {
				rd.click();
				break;
			}
		}
	}

}
