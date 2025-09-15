package pl.warszawa19115.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserProfileManagementTest extends BaseTest {

    @Test
    public void userProfileFlow() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("testuser", "testpassword");

        driver.findElement(By.id("profile-link")).click();
        Assert.assertTrue(driver.getTitle().contains("Profil"), "Nie otwarto strony profilu");

        driver.findElement(By.id("profile-phone")).clear();
        driver.findElement(By.id("profile-phone")).sendKeys("600700800");
        driver.findElement(By.id("profile-save")).click();
        Assert.assertTrue(driver.getPageSource().contains("Zapisano zmiany"), "Brak komunikatu o zapisaniu zmian");

        driver.findElement(By.id("change-password-link")).click();
        driver.findElement(By.id("old-password")).sendKeys("testpassword");
        driver.findElement(By.id("new-password")).sendKeys("newpass123");
        driver.findElement(By.id("confirm-password")).sendKeys("newpass123");
        driver.findElement(By.id("password-save")).click();
        Assert.assertTrue(driver.getPageSource().contains("Hasło zostało zmienione"), "Hasło nie zostało zmienione");

        driver.findElement(By.id("logout-button")).click();
        loginPage.login("testuser", "newpass123");
        Assert.assertTrue(driver.getPageSource().contains("Witaj, testuser"), "Nie udało się zalogować nowym hasłem");
    }
}
