package dataproviders;

import org.testng.annotations.DataProvider;

import utils.ConfigReader;

public class LoginDataProvider {
	
	@DataProvider(name = "validLoginData")
	public Object[][] validLoginData() {
	    return new Object[][] {
	        { ConfigReader.get("username"), ConfigReader.get("password") }
	    };
	}

	@DataProvider(name = "invalidLoginData")
	public Object[][] invalidLoginData() {
	    return new Object[][] {
	        { "Admin", "wrongPass" },
	        { "wrongUser", "admin123" },
	        { "wrongUser", "wrongPass" }
	    };
	}
	    
	 @DataProvider(name="emptyLoginData")
	    public Object[][]  emptyLoginData(){
	    	return new Object[][] {  { "", "" }
	    };
	}

}
