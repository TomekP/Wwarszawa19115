package pl.warszawa19115;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchTest extends BaseTest {

    @Test
    public void searchWithValidQuery() {
        driver.findElement(By.name("q")).sendKeys("odpady", Keys.ENTER);
        assertTrue(driver.getPageSource().contains("odpady"));
    }

    @Test
    public void searchWithInvalidQuery() {
        driver.findElement(By.name("q")).sendKeys("xzyqwe123", Keys.ENTER);
        assertTrue(driver.getPageSource().contains("Brak wyników"));
    }

    @Test
    public void searchWithSpecialChars() {
        driver.findElement(By.name("q")).sendKeys("!@#$%^&*", Keys.ENTER);
        assertTrue(driver.getTitle().contains("Warszawa 19115"));
    }
}
