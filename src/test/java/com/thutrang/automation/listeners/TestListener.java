package com.thutrang.automation.listeners;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.thutrang.automation.base.BaseTest;

public class TestListener implements ITestListener{
	
	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Test FAILED: " + result.getName());
		
		Object currentClass = result.getInstance();
		WebDriver driver = ((BaseTest) currentClass).getDriver();
		
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		
		try {
			FileUtils.copyFile(src, new File("screenshots/" + result.getName() + ".png"));
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test PASSED " + result.getName());
	}

}
