package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.Base;
import base.DriverFactory;
import utils.ActionUtil;
import utils.ConfigReader;
import utils.WaitUtil;

public class LoginPage {
	private WebDriver driver;
	private WaitUtil waitUtil;
	/*
	 * public static void main(String[] args) { LoginPage login=new
	 * LoginPage(driver); login .doLogin(); }
	 */

	private By userName = By.name("username");
	private By passWord = By.name("password");
	private By LoginBtn = By.xpath("//button[@type='submit']");
	private By invalidCredentialMsg = By.xpath("//p[text()='Invalid credentials']");
	private By requiredFieldMessage = By.xpath("//span[text()='Required']");
	private By forgotPasswordLink=By.xpath("//p[normalize-space()='Forgot your password?']");
	private By resetPasswordHeader=By.xpath("//h6[normalize-space()='Reset Password']");

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.waitUtil = new WaitUtil(driver);
	}

	public HomePage login(String username, String password) {
		
		ActionUtil.waitClearAndSend(driver, waitUtil, userName, username, 10);
		ActionUtil.waitClearAndSend(driver, waitUtil, passWord, password, 10);
		ActionUtil.waitAndClick(driver, waitUtil, LoginBtn, 10);
		return new HomePage(driver);
	}

	public String getLoginValidationMessage() {
		waitUtil.waitForValidationState(
		        invalidCredentialMsg,
		        requiredFieldMessage,
		        10
		    );
		if (!driver.findElements(invalidCredentialMsg).isEmpty())
		return ActionUtil.waitAndGetText(driver, waitUtil, invalidCredentialMsg, 10);
		if (!driver.findElements(requiredFieldMessage).isEmpty())
		return ActionUtil.waitAndGetText(driver, waitUtil, requiredFieldMessage, 10);
		return null;
	}
	
	public String gotoForgotPasswordAndGetHeader() {
		ActionUtil.waitAndClick(driver, waitUtil, forgotPasswordLink, 10);
		waitUtil.waitForElementToBeVisible(resetPasswordHeader, 10);
		return driver.findElement(resetPasswordHeader).getText();
		}
}
