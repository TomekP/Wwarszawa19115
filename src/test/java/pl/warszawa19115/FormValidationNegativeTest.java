package pl.warszawa19115.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pl.warszawa19115.pages.RequestFormPage;


public class FormValidationNegativeTest extends BaseTest {

    @Test
    public void formValidationErrors() {
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);

        loginPage.login("testuser", "testpassword");
        homePage.openServiceCatalog();

        driver.findElement(By.xpath("//a[contains(text(),'Podatki lokalne')]")).click();

        driver.findElement(By.id("submit-request")).click();
        Assert.assertTrue(driver.getPageSource().contains("To pole jest wymagane"),
                "Brak komunikatów walidacyjnych dla pustych pól");

        driver.findElement(By.id("pesel")).sendKeys("123ABC");
        driver.findElement(By.id("submit-request")).click();
        Assert.assertTrue(driver.getPageSource().contains("Niepoprawny format PESEL"),
                "Brak komunikatu dla błędnego PESEL");

        String longText = "a".repeat(500);
        driver.findElement(By.id("address")).sendKeys(longText);
        driver.findElement(By.id("submit-request")).click();
        Assert.assertTrue(driver.getPageSource().contains("Przekroczono maksymalną długość"),
                "Nie wykryto zbyt długiego tekstu w polu adres");

        driver.findElement(By.id("amount")).sendKeys("@#$%");
        driver.findElement(By.id("submit-request")).click();
        Assert.assertTrue(driver.getPageSource().contains("Wprowadź poprawną wartość liczbową"),
                "Brak komunikatu o niepoprawnych znakach w polu liczbowym");

        driver.findElement(By.id("pesel")).clear();
        driver.findElement(By.id("pesel")).sendKeys("80010112345");
        driver.findElement(By.id("amount")).clear();
        driver.findElement(By.id("amount")).sendKeys("100");
        driver.findElement(By.id("address")).clear();
        driver.findElement(By.id("address")).sendKeys("Warszawa, ul. Testowa 10");
        driver.findElement(By.id("submit-request")).click();
        Assert.assertTrue(driver.getPageSource().contains("Wniosek został zapisany"),
                "Poprawny wniosek nie został przyjęty");
    }
}
