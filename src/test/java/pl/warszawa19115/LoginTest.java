package pl.warszawa19115;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    @Test
    public void loginWithCorrectCredentials() {
        driver.findElement(By.linkText("Zaloguj")).click();
        driver.findElement(By.linkText("Profil Zaufany")).click();
        //tutaj podajemy dane, jak wiadomo nie podam tutaj przykładu
        assertTrue(driver.getPageSource().contains("Mój profil"));
    }

    @Test
    public void loginWithIncorrectCredentials() {
        driver.findElement(By.linkText("Zaloguj")).click();
        driver.findElement(By.linkText("Profil Zaufany")).click();
        assertTrue(driver.getPageSource().contains("błędny login lub hasło"));
    }

    @Test
    public void loginWithEmptyProfile() {
        assertTrue(driver.getPageSource().contains("Nie masz aktualnych spraw"));
    }
}
