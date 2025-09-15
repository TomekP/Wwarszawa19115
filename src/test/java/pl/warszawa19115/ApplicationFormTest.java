package pl.warszawa19115;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ApplicationFormTest extends BaseTest {

    @Test
    public void submitValidForm() {
        driver.findElement(By.linkText("Usługi")).click();
        driver.findElement(By.linkText("Podatki lokalne")).click();
        driver.findElement(By.id("submit")).click();
        assertTrue(driver.getPageSource().contains("Wniosek został zapisany"));
    }

    @Test
    public void submitInvalidForm() {
        driver.findElement(By.linkText("Usługi")).click();
        driver.findElement(By.linkText("Podatki lokalne")).click();
        driver.findElement(By.id("submit")).click();
        assertTrue(driver.getPageSource().contains("Wypełnij wymagane pola"));
    }
}
