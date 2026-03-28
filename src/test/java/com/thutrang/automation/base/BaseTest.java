package com.thutrang.automation.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.thutrang.automation.driver.DriverManager;
import com.thutrang.automation.utils.ConfigReader;

public class BaseTest {
	
	protected WebDriver driver;
	ConfigReader config = new ConfigReader();
	
	@BeforeMethod
	public void setUp() {
		driver = DriverManager.getDriver(config.get("browser"));
		driver.get(config.get("url"));
		driver.manage().window().maximize();
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	
	public WebDriver getDriver() {
		return driver;
	}

}
