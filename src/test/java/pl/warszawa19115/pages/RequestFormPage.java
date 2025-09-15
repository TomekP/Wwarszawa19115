package pl.warszawa19115.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RequestFormPage {

    private WebDriver driver;

    private By peselField = By.id("pesel");
    private By addressField = By.id("address");
    private By amountField = By.id("amount");
    private By submitButton = By.id("submit-request");

    public RequestFormPage(WebDriver driver) {
        this.driver = driver;
    }

    public void setPesel(String pesel) {
        driver.findElement(peselField).clear();
        driver.findElement(peselField).sendKeys(pesel);
    }

    public void setAddress(String address) {
        driver.findElement(addressField).clear();
        driver.findElement(addressField).sendKeys(address);
    }

    public void setAmount(String amount) {
        driver.findElement(amountField).clear();
        driver.findElement(amountField).sendKeys(amount);
    }

    public void submitForm() {
        driver.findElement(submitButton).click();
    }

    public boolean isValidationErrorDisplayed(String errorMessage) {
        return driver.getPageSource().contains(errorMessage);
    }

    public boolean isSuccessMessageDisplayed(String message) {
        return driver.getPageSource().contains(message);
    }
}
