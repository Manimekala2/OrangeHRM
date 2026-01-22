package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtil {

	private WebDriver driver;
	private WebDriverWait waitUtil;

	public WaitUtil(WebDriver driver) {
		this.driver = driver;
		waitUtil = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public void waitForElementToBeVisible(By locator, int seconds) {
		new WebDriverWait(driver, Duration.ofSeconds(seconds))
				.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public void waitForElementToBePresent(By locator, int seconds) {
		new WebDriverWait(driver, Duration.ofSeconds(seconds))
				.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));

	}
	
	public void waitForValidationState(By invalidMsg, By requiredMsg, int seconds) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));

        wait.until(driver ->
            !driver.findElements(invalidMsg).isEmpty()
            || !driver.findElements(requiredMsg).isEmpty()
            || driver.getCurrentUrl().contains("dashboard")
        );
    }
}
