package pl.warszawa19115;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CityIssueReportTest extends BaseTest {

    @Test
    public void sendValidIssue() {
        driver.findElement(By.linkText("Zgłoś problem")).click();
        driver.findElement(By.id("submit")).click();
        assertTrue(driver.getPageSource().contains("Numer zgłoszenia"));
    }

    @Test
    public void sendInvalidIssue() {
        driver.findElement(By.linkText("Zgłoś problem")).click();
        driver.findElement(By.id("submit")).click();
        assertTrue(driver.getPageSource().contains("Wypełnij wymagane pola"));
    }
}
