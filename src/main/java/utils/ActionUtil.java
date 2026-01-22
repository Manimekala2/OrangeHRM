package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ActionUtil {

	public static void waitAndClick(WebDriver driver, WaitUtil waitUtil, By locator, int timeout) {
		waitUtil.waitForElementToBeVisible(locator, timeout);
		driver.findElement(locator).click();

	}

	public static void waitClearAndSend(WebDriver driver, WaitUtil waitUtil, By locator, String value, int timeout) {
		waitUtil.waitForElementToBeVisible(locator, timeout);
		driver.findElement(locator).clear();
		driver.findElement(locator).sendKeys(value);

	}

	public static String waitAndGetText(WebDriver driver, WaitUtil waitUtil, By locator, int timeout) {
		waitUtil.waitForElementToBeVisible(locator, timeout);
		return driver.findElement(locator).getText();
	}
	
	public static void waitAndSend(WebDriver driver, WaitUtil waitUtil, By locator, String value, int timeout) {
		waitUtil.waitForElementToBeVisible(locator, timeout);
		driver.findElement(locator).sendKeys(value);
		
	}

}
