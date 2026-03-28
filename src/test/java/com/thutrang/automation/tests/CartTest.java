package com.thutrang.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.thutrang.automation.base.BaseTest;
import com.thutrang.automation.pages.CartPage;
import com.thutrang.automation.pages.LoginPage;
import com.thutrang.automation.pages.ProductPage;

@Listeners(com.thutrang.automation.listeners.TestListener.class)
public class CartTest extends BaseTest {
	
	@Test
	public void verifyProductAddedToCart() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");
		String productName = "Sauce Labs Fleece Jacket";
		ProductPage productPage = loginPage.goToProductPage();
		productPage.addProductToCart(productName);
		CartPage cartPage = productPage.goToCartPage();
		Assert.assertTrue(cartPage.verifyProductDisplay(productName));
	}
}
