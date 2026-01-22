package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtil;

public class HomePage {

	private WebDriver driver;
	private WaitUtil waitUtil;

	
	private By dashboardHeader=By.xpath("//h6[text()='Dashboard']");
	private By pimMenu= By.xpath("//span[text()='PIM']");
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		this.waitUtil=new WaitUtil(driver);
	}
	
	
	public String getDashBoardTitle() {
		waitUtil.waitForElementToBeVisible(dashboardHeader,10);
		return driver.findElement(dashboardHeader).getText();
	}
	
	public PIMPage gotoPimPage() {
		waitUtil.waitForElementToBeVisible(pimMenu, 10);
		driver.findElement(pimMenu).click();
		return new PIMPage(driver);
	}
}
