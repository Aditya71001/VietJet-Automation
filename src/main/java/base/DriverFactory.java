package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DriverFactory {
    private static WebDriver driver;
    private static final Logger log = LogManager.getLogger(DriverFactory.class);

    public static WebDriver initDriver() {
        if (driver == null) {
        	log.info("Launching Chrome browser");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }
        return driver;
    }

    public static WebDriver getDriver() {
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
        	log.info("Quitting the browser");
            driver.quit();
            driver = null;
        }
    }
}
