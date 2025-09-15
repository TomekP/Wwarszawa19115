package pl.warszawa19115.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    private By loginButton = By.id("login-button");
    private By trustedProfileOption = By.id("login-profil-zaufany");
    private By peselField = By.id("login-pesel");
    private By passwordField = By.id("login-password");
    private By submitButton = By.id("submit-login");
    private By errorMessage = By.id("login-error");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openLoginPage() {
        driver.findElement(loginButton).click();
    }

    public void chooseTrustedProfile() {
        driver.findElement(trustedProfileOption).click();
    }

    public void loginWithCredentials(String pesel, String password) {
        driver.findElement(peselField).clear();
        driver.findElement(peselField).sendKeys(pesel);

        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);

        driver.findElement(submitButton).click();
    }

    public boolean isLoginErrorDisplayed(String message) {
        return driver.findElement(errorMessage).getText().contains(message);
    }

    public boolean isRedirectedToProfile() {
        return driver.getCurrentUrl().contains("/moj-profil");
    }
}
