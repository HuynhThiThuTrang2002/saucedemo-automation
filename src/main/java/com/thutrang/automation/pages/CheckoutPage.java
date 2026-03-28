package com.thutrang.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.thutrang.automation.base.BasePage;

public class CheckoutPage extends BasePage {

	public CheckoutPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	By firstName = By.id("first-name");
	By lastName = By.id("last-name");
	By postalCode = By.id("postal-code");
	By continueBtn = By.id("continue");
	By finish = By.id("finish");
	
	public void enterFirstName(String text) {
		sendKeysWithActions(firstName, text);
	}
	
	public void enterLastName(String text) {
		sendKeysWithActions(lastName, text);
	}
	
	public void enterPostalCode(String text) {
		sendKeysWithActions(postalCode, text);
	}
	
	public void enterInformationCheckout(String first, String last, String zip) {
		enterFirstName(first);
		enterLastName(last);
		enterPostalCode(zip);
		click(continueBtn);
	}
	
	public ConfirmationPage goToConfirmationPage() {
		click(finish);
		return new ConfirmationPage(driver);
	}

}
