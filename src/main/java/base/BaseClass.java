package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import utils.ConfigLoader;

import java.time.Duration;

public class BaseClass {

	public WebDriver driver;

    protected WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        // Launch browser from BrowserFactory
        driver = BrowserFactory.getDriver();

        // Set timeout from config.properties
        int timeout = Integer.parseInt(ConfigLoader.getProperty("timeout"));
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

        // Navigate to URL
        driver.get(ConfigLoader.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

