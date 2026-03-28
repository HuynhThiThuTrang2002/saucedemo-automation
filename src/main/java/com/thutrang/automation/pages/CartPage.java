package com.thutrang.automation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.thutrang.automation.base.BasePage;

public class CartPage extends BasePage{

	public CartPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".inventory_item_name")
	List<WebElement> cartProducts;
	
	By cartDisplay = By.cssSelector(".cart_item");
	By checkoutBtn = By.id("checkout");
	
	public Boolean verifyProductDisplay(String productName) {
		waitForElementVisible(cartDisplay);
		Boolean match = cartProducts.stream().anyMatch(p->p.getText().equalsIgnoreCase(productName));
		return match;
	}
	
	public CheckoutPage goToCheckoutPage() {
		click(checkoutBtn);
		return new CheckoutPage(driver);
	}

}
