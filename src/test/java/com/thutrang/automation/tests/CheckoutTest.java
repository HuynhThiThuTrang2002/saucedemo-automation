package com.thutrang.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.thutrang.automation.base.BaseTest;
import com.thutrang.automation.pages.CartPage;
import com.thutrang.automation.pages.CheckoutPage;
import com.thutrang.automation.pages.ConfirmationPage;
import com.thutrang.automation.pages.LoginPage;
import com.thutrang.automation.pages.ProductPage;

@Listeners(com.thutrang.automation.listeners.TestListener.class)
public class CheckoutTest extends BaseTest {
	
	@Test
	public void submitOrderTest() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");
		String productName = "Sauce Labs Fleece Jacket";
		ProductPage productPage = loginPage.goToProductPage();
		productPage.addProductToCart(productName);
		CartPage cartPage = productPage.goToCartPage();
		CheckoutPage checkoutPage = cartPage.goToCheckoutPage();
		checkoutPage.enterInformationCheckout("Huynh", "Lanna", "100000");
		ConfirmationPage confirmationPage = checkoutPage.goToConfirmationPage();
		Assert.assertEquals(confirmationPage.getConfirmationMessage(), "Thank you for your order!");
	}

}
