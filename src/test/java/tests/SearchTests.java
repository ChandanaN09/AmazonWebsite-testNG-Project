package tests;


import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ResultsPage;

public class SearchTests extends BaseClass {

    @Test
    public void validSearchTest() {
        // Create object of HomePage
        HomePage home = new HomePage(driver);

        // Perform search
        home.enterSearchText("Laptop");
        home.clickSearchButton();

        // Create object of ResultsPage
        ResultsPage results = new ResultsPage(driver);

        // Validation: Check results are displayed
        Assert.assertTrue(results.isResultsDisplayed(), "❌ Search results not displayed!");
    }
}

