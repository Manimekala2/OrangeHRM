package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;

public class DriverFactory {

    private static ThreadLocal<WebDriver> lDriver = new ThreadLocal<>();

    public static WebDriver initDriver() {

        String browser = ConfigReader.get("browser");

        if (browser == null) {
            throw new RuntimeException("Browser value is null in Config.properties");
        }

        switch (browser.toLowerCase()) {

            case "chrome":
                WebDriverManager.chromedriver().setup();
                lDriver.set(new ChromeDriver());
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                lDriver.set(new FirefoxDriver());
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                lDriver.set(new EdgeDriver());
                break;

            default:
                throw new RuntimeException("Invalid browser name: " + browser);
        }

        if (lDriver.get() == null) {
            throw new RuntimeException("WebDriver initialization failed");
        }

        lDriver.get().manage().window().maximize();
        return lDriver.get();
    }

    public static WebDriver getDriver() {
        return lDriver.get();
    }

    public static void quitDriver() {
        if (lDriver.get() != null) {
            lDriver.get().quit();
            lDriver.remove();
        }
    }
}
