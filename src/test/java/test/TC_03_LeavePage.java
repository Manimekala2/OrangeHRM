package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Base;
import base.DriverFactory;
import pages.LeavePage;
import pages.LoginPage;
import utils.ConfigReader;

public class TC_03_LeavePage extends Base {
	@Test
	public void verifyLeavePageNavigation() {
		LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
		loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));
		LeavePage leavePage = new LeavePage(DriverFactory.getDriver());
		String leaveTextHeader = leavePage.gotoLeaveMenu();
		Assert.assertEquals(leaveTextHeader, "Leave");
		System.out.println("Leave Page is loaded successfully");

	}

	@Test
	public void verifyAssignLeavePageNavigation() {
		LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
		loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));
		LeavePage leavePage = new LeavePage(DriverFactory.getDriver());
		String assignLeaveHeader = leavePage.gotoAssignLeavePage();

		Assert.assertEquals("Assign Leave", assignLeaveHeader);

	}

	@Test(alwaysRun = false)
	public void verifySuccessMessageAfterAssignLeave() {
		LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
		loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));
		LeavePage leavePage = new LeavePage(DriverFactory.getDriver());
		leavePage.gotoAssignLeavePage();

	}

}
