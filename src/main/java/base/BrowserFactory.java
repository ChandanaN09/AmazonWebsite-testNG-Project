package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import utils.ConfigLoader;

public class BrowserFactory {

    // Returns WebDriver based on browser name
    public static WebDriver getDriver() {
        String browser = ConfigLoader.getProperty("browser").toLowerCase();

        WebDriver driver;

        switch (browser) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            default:
                throw new IllegalArgumentException(" Invalid browser name in config: " + browser);
        }

        // Maximize window & return driver
        driver.manage().window().maximize();
        return driver;//to exit from entire method
        
    }
}
