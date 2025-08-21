package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class ResultsPage {
    private WebDriver driver;
    // Locators
    private By productTitles = By.cssSelector("span.a-text-normal");
    private By errorMessage = By.cssSelector("span.a-color-state");
    // Constructor
    public ResultsPage(WebDriver driver) {
        this.driver = driver;
    }
    // Actions
    public boolean isResultsDisplayed() {
        List<WebElement> results = driver.findElements(productTitles);
        return results.size() > 0;
    }
    public String getFirstResultTitle() {
        List<WebElement> results = driver.findElements(productTitles);
        if (results.size() > 0) {
            return results.get(0).getText();
        }
        return null;
    }
    public boolean isErrorMessageDisplayed() {
        return driver.findElements(errorMessage).size() > 0;
    }

    public String getErrorMessage() {
        if (isErrorMessageDisplayed()) {
            return driver.findElement(errorMessage).getText();
        }
        return null;
    }
}

