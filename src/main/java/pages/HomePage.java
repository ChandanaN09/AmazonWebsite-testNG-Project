package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
public class HomePage {
    private WebDriver driver;
    //  Locators
    private By searchBox = By.id("twotabsearchtextbox");
    private By searchButton = By.id("nav-search-submit-button");
    private By suggestionList = By.cssSelector("div.s-suggestion-container");
    private By departmentDropdown = By.id("searchDropdownBox");
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }
    public boolean isSearchBoxDisplayed() {
        return driver.findElement(searchBox).isDisplayed();
    }
    public void enterSearchText(String product) {
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(product);
    }
    public void clickSearchButton() {
        driver.findElement(searchButton).click();
    }
    public void searchUsingEnter(String product) {
        driver.findElement(searchBox).sendKeys(product + Keys.ENTER);
    }
    public List<WebElement> getSuggestions() {
        return driver.findElements(suggestionList);
    }
    public void selectSuggestion(int index) {
        List<WebElement> suggestions = getSuggestions();
        if (index < suggestions.size()) {
            suggestions.get(index).click();
        }}
    public void selectDepartment(String departmentName) {
        Select select = new Select(driver.findElement(departmentDropdown));
        select.selectByVisibleText(departmentName);
    }
public void pressEnterInSearchBox() {
    driver.findElement(searchBox).sendKeys(Keys.ENTER);
}

}
