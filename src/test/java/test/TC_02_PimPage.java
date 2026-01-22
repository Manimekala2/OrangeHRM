package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Base;
import base.DriverFactory;
import pages.HomePage;
import pages.LoginPage;
import pages.PIMPage;
import utils.ConfigReader;

public class TC_02_PimPage extends Base {

	@Test
	public void verifyPIMmenuNavigation() {
	LoginPage login=new LoginPage(DriverFactory.getDriver());
	HomePage home=login.login();	
	PIMPage pim=home.gotoPimPage();
	Assert.assertTrue(pim.isPimDisplayed(), "PIM");
	}
}
