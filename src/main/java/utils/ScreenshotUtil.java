package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import base.DriverFactory;

public class ScreenshotUtil {

    public static String takeScreenshot(String screenshotName) {

        WebDriver driver = DriverFactory.getDriver();

        if (driver == null) {
            System.out.println("Driver is null. Screenshot not captured.");
            return null;
        }

        try {
            String dirPath = System.getProperty("user.dir") + "/screenshots";
            File dir = new File(dirPath);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String timeStamp =
                    new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

            String filePath =
                    dirPath + "/" + screenshotName + "_" + timeStamp + ".png";

            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File(filePath));

            return filePath; 

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
