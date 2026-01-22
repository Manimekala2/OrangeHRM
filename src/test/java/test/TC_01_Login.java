package test;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.Base;
import base.DriverFactory;
import dataproviders.LoginDataProvider;
import pages.HomePage;
import pages.LoginPage;

public class TC_01_Login extends Base {

	@Test(groups= {"smoke","regression"},dataProvider = "validLoginData", dataProviderClass = LoginDataProvider.class)
	public void verifyValidLogin(String username, String password) {

		LoginPage login = new LoginPage(DriverFactory.getDriver());
		HomePage home = login.login(username, password);
		Assert.assertEquals(home.getDashBoardTitle(), "Dashboard", "You are in home page");
	}

	@Test(groups = {"regression"}, dataProvider = "invalidLoginData", dataProviderClass = LoginDataProvider.class)
	void verifyInValidLogin(String username, String password) {
		LoginPage login = new LoginPage(DriverFactory.getDriver());
		login.login(username, username);
		Assert.assertEquals(login.getLoginValidationMessage(), "Invalid credentials", "Error messsage is incorrect");
	}

	@Test(groups = {"regression"}, dataProvider = "emptyLoginData", dataProviderClass = LoginDataProvider.class)
	public void verifyEmptyLoginValidation(String username, String password) {

		LoginPage login = new LoginPage(DriverFactory.getDriver());
		login.login(username, password);

		Assert.assertEquals(login.getLoginValidationMessage(), "Required", "Required validation message is incorrect");
	}
    @Test(groups = {"regression"})
    	public void verifyForgotPasswordLink() {
    		LoginPage login=new LoginPage(DriverFactory.getDriver());
    	String HeaderText=login.gotoForgotPasswordAndGetHeader();
    	Assert.assertEquals(HeaderText,"Reset Password","Reset Password text is not matching");
    	}
	
}
