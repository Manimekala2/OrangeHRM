package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.ActionUtil;
import utils.WaitUtil;

public class LeavePage {

    private WebDriver driver;
    private WaitUtil waitUtil;

    private By leaveMenu =
            By.xpath("//span[normalize-space()='Leave']");

    private By leavePageHeader =
            By.xpath("//h6[normalize-space()='Leave']");

    // 🔑 NEW – parent container for Leave top tabs
    private By leaveTopNav =
            By.xpath("//header//nav[contains(@class,'oxd-topbar-body-nav')]");
    private By assignLeaveMenu =
    	    By.xpath("//a[@href='/web/index.php/leave/assignLeave']");


    private By assignLeaveHeader =
            By.xpath("//h6[normalize-space()='Assign Leave']");

    private By employeeNameInput =
            By.xpath("//input[@placeholder='Type for hints...']");

    private By employeeOptions =
            By.xpath("//div[@role='listbox']//span");

    public LeavePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtil = new WaitUtil(driver);
    }

    // 1️⃣ Navigate to Leave page
    public String gotoLeaveMenu() {
        ActionUtil.waitAndClick(driver, waitUtil, leaveMenu, 10);

        // 🔑 wait until Leave module is fully loaded
        waitUtil.waitForElementToBeVisible(leaveTopNav, 10);

        return ActionUtil.waitAndGetText(
                driver, waitUtil, leavePageHeader, 10);
    }

    // 2️⃣ Navigate to Assign Leave tab
    public String gotoAssignLeavePage() {

        ActionUtil.waitAndClick(driver, waitUtil, assignLeaveMenu, 10);

        return ActionUtil.waitAndGetText(
                driver, waitUtil, assignLeaveHeader, 10);
    }

    // 3️⃣ Enter employee name (auto-suggest)
    public void enterEmployeeName(String employeeName) {

        ActionUtil.waitAndSend(
                driver, waitUtil, employeeNameInput, employeeName, 10);

        waitUtil.waitForElementToBeVisible(employeeOptions, 10);

        List<WebElement> options = driver.findElements(employeeOptions);
        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase(employeeName)) {
                option.click();
                break;
            }
        }
    }
}
