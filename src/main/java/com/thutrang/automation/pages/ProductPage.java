package com.thutrang.automation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.thutrang.automation.base.BasePage;

public class ProductPage extends BasePage {
	
	public ProductPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".inventory_item")
	List<WebElement> products;
	
	By productContainer = By.cssSelector(".inventory_item");
	By productBy = By.cssSelector(".inventory_item_name");
	By addToCartBtn = By.cssSelector(".btn_inventory");
	
	public List<WebElement> getProductList() {
		waitForElementVisible(productContainer);
		return products;
	}
	
	public WebElement getProductName(String productName) {
		WebElement prod = getProductList().stream().filter(p->p.findElement(productBy).getText().equalsIgnoreCase(productName)).findFirst().orElse(null);
		return prod;
	}
	
	public void addProductToCart(String productName) {
		WebElement prod = getProductName(productName);
		
		if (prod == null) {
		    throw new RuntimeException("Product not found: " + productName);
		}
		
		prod.findElement(addToCartBtn).click();
	}

}
