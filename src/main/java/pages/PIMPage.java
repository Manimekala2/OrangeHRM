package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import utils.WaitUtil;

public class PIMPage {

	private WebDriver driver;
	private WaitUtil waitUtil;

	private By employeeName = By.cssSelector("input[placeholder='Type for hints...'])");
	private By employeeID = By
			.xpath("//label[text()='Employee Id']/ancestor::div[contains(@class,'oxd-input-group')]//input");
	private By pimHeader = By.xpath("//h6[text()='PIM']");

	public PIMPage(WebDriver driver) {
		this.driver = driver;
		this.waitUtil = new WaitUtil(driver);
	}
	
	

	public void addEmployeeName() {
		driver.findElement(employeeName).sendKeys("Ravi M B");
		driver.findElement(employeeID).sendKeys("3322");
	}

	public boolean isPimDisplayed() {
		waitUtil.waitForElementToBeVisible(pimHeader, 10);
		return driver.findElement(pimHeader).isDisplayed();
	}
}
	