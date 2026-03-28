package com.thutrang.automation.base;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.thutrang.automation.pages.CartPage;

//chua common actions UI, giam duplicate code, tang kha nang maintain
public class BasePage {
	
	protected WebDriver driver;
	
	public BasePage(WebDriver driver) {
		this.driver = driver;
	}
	
	By cartCount = By.cssSelector(".shopping_cart_badge");
	By cartIcon = By.cssSelector(".shopping_cart_link");
	
	public void click(By element) {
		waitForElementVisible(element);
		driver.findElement(element).click();
	}
	
	public void sendKeys(By element, String text) {
		waitForElementVisible(element);
		driver.findElement(element).sendKeys(text);
	}
	
	public String getText(By element) {
		waitForElementVisible(element);
		return driver.findElement(element).getText();
	}
	
	public void waitForElementVisible(By element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(element));
	}
	
	public void sendKeysWithActions(By element, String text) {
		waitForElementVisible(element);
		Actions actions = new Actions(driver);
		actions.sendKeys(driver.findElement(element), text).perform();
	}
	
	public int getCartCount() {
	    List<WebElement> badges = driver.findElements(cartCount);
	    if(badges.size() == 0) {
	    	return 0;
	    }
	    else {
	    	return Integer.parseInt(badges.get(0).getText());
	    }
	}

	public CartPage goToCartPage() {
	    click(cartIcon);
	    return new CartPage(driver);
	}

}
