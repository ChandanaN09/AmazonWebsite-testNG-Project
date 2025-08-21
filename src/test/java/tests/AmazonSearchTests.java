package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ResultsPage;
import org.openqa.selenium.*;

public class AmazonSearchTests extends BaseClass {

    @Test
    public void SearchBoxVisibleTest() {
        HomePage home = new HomePage(driver);

        boolean isDisplayed = home.isSearchBoxDisplayed();
        Assert.assertTrue(isDisplayed, " Search box is not visible on Amazon home page!");

        System.out.println(" Search box is visible on Amazon home page.");
    }
        @Test
        public void validSearchTest() {
            HomePage home = new HomePage(driver);
            home.enterSearchText("Laptop");
            home.clickSearchButton();

            ResultsPage results = new ResultsPage(driver);
            boolean hasResults = results.isResultsDisplayed();

            Assert.assertTrue(hasResults, " No results found for valid product search!");
            System.out.println("Results are displayed for Laptop search.");
        }
     //  Test 3: Blank search
        @Test
        public void blankSearchTest() {
            HomePage home = new HomePage(driver);

            // Keep box empty and click search
            home.enterSearchText("");
            home.clickSearchButton();

            // Since we didn't type anything, search box should still be visible on home page
            boolean isDisplayed = home.isSearchBoxDisplayed();
            Assert.assertTrue(isDisplayed, " Blank search navigated away from home page!");

            System.out.println(" Blank search kept us on the home page (no results page).");
        }

     //  Test 4: Single character suggestion
        @Test
        public void singleCharSuggestionTest() throws InterruptedException {
            HomePage home = new HomePage(driver);

            // Type a single character
            home.enterSearchText("a");

            // Wait a bit for suggestions to load
            Thread.sleep(2000);

            // Get suggestion list
            int suggestionCount = home.getSuggestions().size();

            Assert.assertTrue(suggestionCount > 0, " No suggestions displayed for single character input!");
            System.out.println(" Suggestions are displayed for single character input. Count: " + suggestionCount);
        }
     // Test 5: Suggestion click
        @Test
        public void suggestionClickTest() throws InterruptedException {
            HomePage home = new HomePage(driver);
            // Type a single character
            home.enterSearchText("a");

            // Wait for suggestions to load
            Thread.sleep(2000);
            // Click on the first suggestion (index 0)
            home.selectSuggestion(0);
            // Verify results page is displayed
            ResultsPage results = new ResultsPage(driver);
            boolean hasResults = results.isResultsDisplayed();

            Assert.assertTrue(hasResults, " No results displayed after clicking suggestion!");
            System.out.println("Clicking on suggestion navigated to results page.");
        }
     // Test 6: Department filter test
        @Test
        public void departmentFilterTest() throws InterruptedException {
            HomePage home = new HomePage(driver);
            // Select "Books" department
            home.selectDepartment("Books");
            // Type a product in that department
            home.enterSearchText("Harry Potter");
            Thread.sleep(2000); // wait for suggestions
            // Get first suggestion
            String firstSuggestion = home.getSuggestions().get(0).getText();

            Assert.assertTrue(firstSuggestion.toLowerCase().contains("harry potter"),
                    " First suggestion does not match expected product in Books department!");

            System.out.println(" Department filter worked. First suggestion: " + firstSuggestion);
        }
     //  Test 7: Long string search
        @Test
        public void longStringSearchTest() {
            HomePage home = new HomePage(driver);

            // Create a long string (500+ characters but < 650)
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 100; i++) {
                sb.append("Laptop ");
            }
            String longSearch = sb.toString();

            // Enter and search
            home.enterSearchText(longSearch);
            home.clickSearchButton();

            // Verify results page is displayed
            ResultsPage results = new ResultsPage(driver);
            boolean hasResults = results.isResultsDisplayed();

            Assert.assertTrue(hasResults, "No results displayed for long string search!");
            System.out.println("Long string search worked. Results displayed.");
        }
     // Test 8: Gibberish search (alphanumeric random input)
        @Test
        public void gibberishSearchTest() {
            HomePage home = new HomePage(driver);

            // Random alphanumeric string
            String gibberish = "abc123xyz987qwerty";

            // Enter and search
            home.enterSearchText(gibberish);
            home.clickSearchButton();

            ResultsPage results = new ResultsPage(driver);

            // Either results should show OR Amazon should display "No results"
            boolean hasResults = results.isResultsDisplayed();
            boolean hasError = results.isErrorMessageDisplayed();

            Assert.assertTrue(hasResults || hasError, 
                " Neither results nor error message displayed for gibberish search!");

            if (hasResults) {
                System.out.println("Results displayed even for gibberish input: " + gibberish);
            } else if (hasError) {
                System.out.println("Error message displayed for gibberish input: " + results.getErrorMessage());
            }
        }
     // Test9: Verify search button cursor changes to hand (pointer) on hover
        @Test
        public void searchButtonCursorTest() {
            HomePage home = new HomePage(driver);

            // Get the search button element
            WebElement searchBtn = driver.findElement(By.id("nav-search-submit-button"));

            // Fetch CSS value for cursor
            String cursorType = searchBtn.getCssValue("cursor");

            // Validate if cursor is 'pointer' (hand icon)
            Assert.assertEquals(cursorType, "pointer", " Cursor is not hand shape (pointer) on hover!");
            System.out.println(" Cursor changes to hand (pointer) when hovering on search button.");
        }

     
     //  Test: Submit text by pressing Enter key in search box
        @Test
        public void submitByEnterKeyTest() {
            HomePage home = new HomePage(driver);

            // Step 1: Enter product name
            home.enterSearchText("Watches");

            // Step 2: Press Enter
            home.pressEnterInSearchBox();

            // Step 3: Validate results page is displayed
            ResultsPage results = new ResultsPage(driver);
            boolean hasResults = results.isResultsDisplayed();

            Assert.assertTrue(hasResults, " Results not displayed after pressing Enter!");
            System.out.println(" Pressing Enter key successfully submitted search and loaded results.");
        }

   
        
        
    }

