package base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import base.DriverFactory;
import utils.ConfigReader;
import utils.ScreenshotUtil;

public class Base {
	protected WebDriver driver;
	
	/*
	 * public static void main(String[] args) { Base b=new Base(); b.setUP();
	 * b.tearDown(); }
	 */
    @BeforeMethod(alwaysRun = true)
    public  void setUP() {
    	    DriverFactory.initDriver();
    	    driver = DriverFactory.getDriver();
    	    if (driver == null) {
                throw new RuntimeException("Driver is NULL in @BeforeMethod");
            }
    	  
    	    driver.get(ConfigReader.get("baseUrl"));
    }
    
   
    
    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        DriverFactory.quitDriver();
    }

}
