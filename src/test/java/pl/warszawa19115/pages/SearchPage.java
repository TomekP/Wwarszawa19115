package pl.warszawa19115.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage {

    private WebDriver driver;

    private By searchInput = By.id("search-input");
    private By searchButton = By.id("search-button");
    private By resultsContainer = By.id("results");
    private By noResultsMessage = By.id("no-results");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchFor(String query) {
        driver.findElement(searchInput).clear();
        driver.findElement(searchInput).sendKeys(query);
        driver.findElement(searchButton).click();
    }

    public boolean isResultVisible(String expected) {
        return driver.findElement(resultsContainer).getText().contains(expected);
    }

    public boolean isNoResultsDisplayed() {
        return driver.findElement(noResultsMessage).isDisplayed();
    }
}
