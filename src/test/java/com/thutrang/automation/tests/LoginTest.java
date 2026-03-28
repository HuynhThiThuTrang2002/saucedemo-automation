package com.thutrang.automation.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.thutrang.automation.base.BaseTest;
import com.thutrang.automation.pages.LoginPage;

@Listeners(com.thutrang.automation.listeners.TestListener.class)
public class LoginTest extends BaseTest {

	@Test(dataProvider="loginData")
	public void loginTest(String username, String password, Boolean isSuccess) {
		// TODO Auto-generated method stub
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(username, password);
		
		if(isSuccess) {
			assert driver.getCurrentUrl().contains("inventory");
		}
		else {
			Assert.assertEquals(loginPage.getBlockMessage(), "Epic sadface: Sorry, this user has been locked out.");
		}
	}
	
	@DataProvider(name="loginData")
	public Object[][] loginData() {
		return new Object[][] {
			{"standard_user", "secret_sauce", true},
			{"locked_out_user", "secret_sauce", false}
		};
	}

}
