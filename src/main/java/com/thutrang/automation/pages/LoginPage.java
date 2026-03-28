package com.thutrang.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.thutrang.automation.base.BasePage;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
	}
	
	By usernameEle = By.id("user-name");
	By passwordEle = By.id("password");
	By loginbtnEle = By.id("login-button");
	By blockMessage = By.cssSelector("h3[data-test='error']");
	
	//reuse tung step, debug de, scale tot
	public void enterUsername(String username) {
		sendKeys(usernameEle, username);
	}
	
	public void enterPassword(String password) {
		sendKeys(passwordEle, password);
	}
	
	public void clickLogin() {
		click(loginbtnEle);
	}
	
	public void login(String username, String password) {
		enterUsername(username);
		enterPassword(password);
		clickLogin();
	}
	
	public String getBlockMessage() {
		waitForElementVisible(blockMessage);
		return getText(blockMessage);
	}
	
	public ProductPage goToProductPage()
	{
		ProductPage productPage = new ProductPage(driver);
		return productPage;
	}

}
