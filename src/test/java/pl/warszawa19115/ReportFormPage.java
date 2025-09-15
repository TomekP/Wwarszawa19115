package pl.warszawa19115.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ReportFormPage {
    private WebDriver driver;

    private By categoryDropdown = By.id("report-category");
    private By descriptionField = By.id("report-description");
    private By addressField = By.id("report-address");
    private By submitButton = By.id("report-submit");
    private By errorMessage = By.cssSelector(".error-message");
    private By successMessage = By.cssSelector(".success-message");

    public ReportFormPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillReport(String category, String description, String address) {
        driver.findElement(categoryDropdown).sendKeys(category);
        driver.findElement(descriptionField).sendKeys(description);
        driver.findElement(addressField).sendKeys(address);
    }

    public void submit() {
        driver.findElement(submitButton).click();
    }

    public boolean isErrorVisible() {
        return !driver.findElements(errorMessage).isEmpty();
    }

    public boolean isSuccessVisible() {
        return !driver.findElements(successMessage).isEmpty();
    }
}
