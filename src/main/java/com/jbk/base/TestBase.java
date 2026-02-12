package com.jbk.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.jbk.pages.LoginPage;
import com.jbk.utilities.ReadProperties;

public class TestBase {


	public static WebDriver driver = null;
	public static Logger logger = LogManager.getLogger(TestBase.class);
	LoginPage lp;
    
	public void lanchingApplication() {
		logger.info("lunching an application");
		driver.get(ReadProperties.readConfig("url"));
		lp = new LoginPage(driver);
	}
	
	public WebDriver initialization() {
		String browser = ReadProperties.readConfig("browser");
        logger.info("initializing browser with name :- "+browser);
        
		if (browser.equalsIgnoreCase("chrome")) {
			//ChromeOptions option = new ChromeOptions();
		   // option.addArguments("--headless");
			//driver = new ChromeDriver(option);
			driver = new ChromeDriver();
			lanchingApplication();
			logger.info("chrome browser initialize");
			return driver;
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
			lanchingApplication();
			logger.info("firefox browser initialize");
			return driver;
		}
		return null;	
		
		
	}
}
