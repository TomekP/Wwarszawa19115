package pl.warszawa19115.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {
    private WebDriver driver;

    private By searchField = By.id("search-input");
    private By searchButton = By.id("search-button");
    private By logoutButton = By.id("logout-button");
    private By historyLink = By.id("history-link");
    private By newReportButton = By.id("new-report-button");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchReport(String text) {
        driver.findElement(searchField).sendKeys(text);
        driver.findElement(searchButton).click();
    }

    public void openReportForm() {
        driver.findElement(newReportButton).click();
    }

    public void openHistory() {
        driver.findElement(historyLink).click();
    }

    public void logout() {
        driver.findElement(logoutButton).click();
    }
}
